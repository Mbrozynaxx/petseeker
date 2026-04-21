import sharp from 'sharp';
import path from 'path';
import fs from 'fs/promises';
import { v4 as uuidv4 } from 'uuid';

const UPLOAD_DIR = process.env.UPLOAD_DIR ?? 'backend/uploads';
const MAX_DIMENSION = 2000;
const THUMBNAIL_SIZE = 200;
const JPEG_QUALITY = 85;

export async function processAndSavePhoto(
  inputBuffer: Buffer,
  _originalName: string
): Promise<{ filePath: string; thumbnailPath: string }> {
  await fs.mkdir(UPLOAD_DIR, { recursive: true });
  const id = uuidv4();
  const ext = '.jpg';
  const filename = `${id}${ext}`;
  const thumbFilename = `${id}_thumb${ext}`;
  const filePath = path.join(UPLOAD_DIR, filename);
  const thumbnailPath = path.join(UPLOAD_DIR, thumbFilename);

  // Compress + resize main photo
  await sharp(inputBuffer)
    .resize(MAX_DIMENSION, MAX_DIMENSION, { fit: 'inside', withoutEnlargement: true })
    .jpeg({ quality: JPEG_QUALITY })
    .toFile(filePath);

  // Generate thumbnail
  await sharp(inputBuffer)
    .resize(THUMBNAIL_SIZE, THUMBNAIL_SIZE, { fit: 'cover' })
    .jpeg({ quality: 80 })
    .toFile(thumbnailPath);

  return { filePath, thumbnailPath };
}

export async function deletePhotoFiles(filePath: string, thumbnailPath: string): Promise<void> {
  await Promise.allSettled([
    fs.unlink(filePath),
    fs.unlink(thumbnailPath),
  ]);
}
