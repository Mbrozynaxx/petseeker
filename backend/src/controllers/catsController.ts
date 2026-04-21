import { Request, Response, NextFunction } from 'express';
import { query } from '../db/connection';
import { Cat, Encounter } from '../models/types';

export async function createCat(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const { name, profile_photo_id } = req.body as {
      name?: string;
      profile_photo_id?: string;
    };

    const result = await query<Cat>(
      `INSERT INTO cats (name, profile_photo_id)
       VALUES ($1, $2)
       RETURNING *`,
      [name ?? null, profile_photo_id ?? null]
    );

    res.status(201).json(result.rows[0]);
  } catch (err) {
    next(err);
  }
}

export async function listCats(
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

    const [catsResult, countResult] = await Promise.all([
      query<Cat>(
        `SELECT c.*
         FROM cats c
         LEFT JOIN (
           SELECT cat_id, MAX(timestamp) AS last_seen
           FROM encounters
           GROUP BY cat_id
         ) e ON e.cat_id = c.id
         ORDER BY e.last_seen DESC NULLS LAST, c.created_at DESC
         LIMIT $1 OFFSET $2`,
        [limit, offset]
      ),
      query<{ count: string }>('SELECT COUNT(*) AS count FROM cats'),
    ]);

    res.json({
      cats: catsResult.rows,
      total: parseInt(countResult.rows[0]?.count ?? '0', 10),
      page,
      limit,
    });
  } catch (err) {
    next(err);
  }
}

export async function getCat(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const { id } = req.params;

    const [catResult, encountersResult] = await Promise.all([
      query<Cat>('SELECT * FROM cats WHERE id = $1', [id]),
      query<Encounter>(
        `SELECT * FROM encounters WHERE cat_id = $1 ORDER BY timestamp DESC LIMIT 5`,
        [id]
      ),
    ]);

    if (catResult.rows.length === 0) {
      res.status(404).json({ error: 'Cat not found' });
      return;
    }

    res.json({
      ...catResult.rows[0],
      recent_encounters: encountersResult.rows,
    });
  } catch (err) {
    next(err);
  }
}

export async function updateCat(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const { id } = req.params;
    const { name, profile_photo_id } = req.body as {
      name?: string;
      profile_photo_id?: string;
    };

    const existing = await query<Cat>('SELECT id FROM cats WHERE id = $1', [id]);
    if (existing.rows.length === 0) {
      res.status(404).json({ error: 'Cat not found' });
      return;
    }

    const result = await query<Cat>(
      `UPDATE cats
       SET name = COALESCE($1, name),
           profile_photo_id = COALESCE($2, profile_photo_id),
           updated_at = NOW()
       WHERE id = $3
       RETURNING *`,
      [name ?? null, profile_photo_id ?? null, id]
    );

    res.json(result.rows[0]);
  } catch (err) {
    next(err);
  }
}

export async function deleteCat(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const { id } = req.params;

    const result = await query<Cat>('DELETE FROM cats WHERE id = $1 RETURNING id', [id]);
    if (result.rows.length === 0) {
      res.status(404).json({ error: 'Cat not found' });
      return;
    }

    res.status(204).send();
  } catch (err) {
    next(err);
  }
}

export async function searchCats(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const q = (req.query['q'] as string) || '';

    const result = await query<Cat>(
      `SELECT * FROM cats WHERE name ILIKE $1 ORDER BY created_at DESC`,
      [`%${q}%`]
    );

    res.json(result.rows);
  } catch (err) {
    next(err);
  }
}
