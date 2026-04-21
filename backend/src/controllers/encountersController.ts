import { Request, Response, NextFunction } from 'express';
import { query } from '../db/connection';
import { Encounter, Photo } from '../models/types';

export async function createEncounter(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const {
      cat_id,
      location_lat,
      location_lng,
      location_accuracy_meters,
      notes,
      timestamp,
    } = req.body as {
      cat_id: string;
      location_lat?: number;
      location_lng?: number;
      location_accuracy_meters?: number;
      notes?: string;
      timestamp?: string;
    };

    const result = await query<Encounter>(
      `INSERT INTO encounters
         (cat_id, location_lat, location_lng, location_accuracy_meters, notes, timestamp)
       VALUES ($1, $2, $3, $4, $5, COALESCE($6::timestamptz, NOW()))
       RETURNING *`,
      [
        cat_id,
        location_lat ?? null,
        location_lng ?? null,
        location_accuracy_meters ?? null,
        notes ?? null,
        timestamp ?? null,
      ]
    );

    res.status(201).json(result.rows[0]);
  } catch (err) {
    next(err);
  }
}

export async function listEncounters(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const page = Math.max(1, parseInt((req.query['page'] as string) || '1', 10));
    const limit = Math.min(
      100,
      Math.max(1, parseInt((req.query['limit'] as string) || '20', 10))
    );
    const offset = (page - 1) * limit;

    const [encountersResult, countResult] = await Promise.all([
      query<Encounter>(
        `SELECT * FROM encounters ORDER BY timestamp DESC LIMIT $1 OFFSET $2`,
        [limit, offset]
      ),
      query<{ count: string }>('SELECT COUNT(*) AS count FROM encounters'),
    ]);

    res.json({
      encounters: encountersResult.rows,
      total: parseInt(countResult.rows[0]?.count ?? '0', 10),
      page,
      limit,
    });
  } catch (err) {
    next(err);
  }
}

interface EncounterWithPhotoCount extends Encounter {
  photo_count: string;
}

export async function listEncountersByCat(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const catId = req.params['id'] ?? req.params['catId'];

    const result = await query<EncounterWithPhotoCount>(
      `SELECT e.*, COUNT(p.id) AS photo_count
       FROM encounters e
       LEFT JOIN photos p ON p.encounter_id = e.id
       WHERE e.cat_id = $1
       GROUP BY e.id
       ORDER BY e.timestamp DESC`,
      [catId]
    );

    res.json(result.rows);
  } catch (err) {
    next(err);
  }
}

interface EncounterWithPhotos extends Encounter {
  photos: Photo[];
}

export async function getEncounter(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const { id } = req.params;

    const [encounterResult, photosResult] = await Promise.all([
      query<Encounter>('SELECT * FROM encounters WHERE id = $1', [id]),
      query<Photo>('SELECT * FROM photos WHERE encounter_id = $1 ORDER BY created_at ASC', [
        id,
      ]),
    ]);

    if (encounterResult.rows.length === 0) {
      res.status(404).json({ error: 'Encounter not found' });
      return;
    }

    const response: EncounterWithPhotos = {
      ...encounterResult.rows[0],
      photos: photosResult.rows,
    };

    res.json(response);
  } catch (err) {
    next(err);
  }
}

export async function updateEncounter(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const { id } = req.params;
    const {
      location_lat,
      location_lng,
      location_accuracy_meters,
      notes,
      timestamp,
    } = req.body as {
      location_lat?: number;
      location_lng?: number;
      location_accuracy_meters?: number;
      notes?: string;
      timestamp?: string;
    };

    const existing = await query<Encounter>(
      'SELECT id FROM encounters WHERE id = $1',
      [id]
    );
    if (existing.rows.length === 0) {
      res.status(404).json({ error: 'Encounter not found' });
      return;
    }

    const result = await query<Encounter>(
      `UPDATE encounters
       SET location_lat = COALESCE($1, location_lat),
           location_lng = COALESCE($2, location_lng),
           location_accuracy_meters = COALESCE($3, location_accuracy_meters),
           notes = COALESCE($4, notes),
           timestamp = COALESCE($5::timestamptz, timestamp)
       WHERE id = $6
       RETURNING *`,
      [
        location_lat ?? null,
        location_lng ?? null,
        location_accuracy_meters ?? null,
        notes ?? null,
        timestamp ?? null,
        id,
      ]
    );

    res.json(result.rows[0]);
  } catch (err) {
    next(err);
  }
}

export async function deleteEncounter(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const { id } = req.params;

    const result = await query<Encounter>(
      'DELETE FROM encounters WHERE id = $1 RETURNING id',
      [id]
    );
    if (result.rows.length === 0) {
      res.status(404).json({ error: 'Encounter not found' });
      return;
    }

    res.status(204).send();
  } catch (err) {
    next(err);
  }
}
