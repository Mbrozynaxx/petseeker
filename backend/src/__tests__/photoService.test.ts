import sharp from 'sharp';
import fs from 'fs/promises';
import { processAndSavePhoto, deletePhotoFiles } from '../services/photoService';

// Mock sharp and fs
jest.mock('sharp');
jest.mock('fs/promises');

const mockSharp = sharp as jest.MockedFunction<typeof sharp>;

describe('photoService', () => {
  beforeEach(() => jest.clearAllMocks());

  describe('processAndSavePhoto', () => {
    it('creates main photo and thumbnail', async () => {
      const mockPipeline = {
        resize: jest.fn().mockReturnThis(),
        jpeg: jest.fn().mockReturnThis(),
        toFile: jest.fn().mockResolvedValue({}),
      };
      (mockSharp as any).mockReturnValue(mockPipeline);
      (fs.mkdir as jest.Mock).mockResolvedValue(undefined);

      const result = await processAndSavePhoto(Buffer.from('test'), 'test.jpg');
      expect(result.filePath).toContain('.jpg');
      expect(result.thumbnailPath).toContain('_thumb');
      expect(mockPipeline.toFile).toHaveBeenCalledTimes(2);
    });
  });

  describe('deletePhotoFiles', () => {
    it('deletes both files', async () => {
      (fs.unlink as jest.Mock).mockResolvedValue(undefined);
      await deletePhotoFiles('path/main.jpg', 'path/thumb.jpg');
      expect(fs.unlink).toHaveBeenCalledTimes(2);
    });

    it('does not throw if file missing', async () => {
      (fs.unlink as jest.Mock).mockRejectedValue(new Error('ENOENT'));
      await expect(deletePhotoFiles('a', 'b')).resolves.not.toThrow();
    });
  });
});
