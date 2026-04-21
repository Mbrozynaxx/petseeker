import { Request, Response, NextFunction } from 'express';
import path from 'path';
import { query } from '../db/connection';
import { Photo } from '../models/types';
import { processAndSavePhoto, deletePhotoFiles } from '../services/photoService';

export async function uploadPhoto(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    if (!req.file) {
      res.status(400).json({ error: 'No photo file provided' });
      return;
    }

    const { encounter_id, cat_id } = req.body as {
      encounter_id?: string;
      cat_id?: string;
    };

    if (!encounter_id && !cat_id) {
      res.status(400).json({ error: 'At least one of encounter_id or cat_id is required' });
      return;
    }

    const { filePath, thumbnailPath } = await processAndSavePhoto(
      req.file.buffer,
      req.file.originalname
    );

    const result = await query<Photo>(
      `INSERT INTO photos (encounter_id, cat_id, file_path, thumbnail_path)
       VALUES ($1, $2, $3, $4)
       RETURNING *`,
      [encounter_id ?? null, cat_id ?? null, filePath, thumbnailPath]
    );

    res.status(201).json(result.rows[0]);
  } catch (err) {
    next(err);
  }
}

export async function servePhoto(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const { id } = req.params;

    const result = await query<Photo>('SELECT * FROM photos WHERE id = $1', [id]);

    if (result.rows.length === 0) {
      res.status(404).json({ error: 'Photo not found' });
      return;
    }

    const photo = result.rows[0];
    res.sendFile(path.resolve(photo.file_path));
  } catch (err) {
    next(err);
  }
}

export async function serveThumbnail(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const { id } = req.params;

    const result = await query<Photo>('SELECT * FROM photos WHERE id = $1', [id]);

    if (result.rows.length === 0) {
      res.status(404).json({ error: 'Photo not found' });
      return;
    }

    const photo = result.rows[0];
    res.sendFile(path.resolve(photo.thumbnail_path));
  } catch (err) {
    next(err);
  }
}

export async function deletePhoto(
  req: Request,
  res: Response,
  next: NextFunction
): Promise<void> {
  try {
    const { id } = req.params;

    const result = await query<Photo>(
      'DELETE FROM photos WHERE id = $1 RETURNING *',
      [id]
    );

    if (result.rows.length === 0) {
      res.status(404).json({ error: 'Photo not found' });
      return;
    }

    const photo = result.rows[0];
    await deletePhotoFiles(photo.file_path, photo.thumbnail_path);

    res.status(204).send();
  } catch (err) {
    next(err);
  }
}
