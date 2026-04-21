import request from 'supertest';

// Mock DB before importing app
jest.mock('../db/connection', () => ({
  query: jest.fn(),
}));

import app from '../app';
import { query } from '../db/connection';

const mockQuery = query as jest.MockedFunction<typeof query>;

describe('Cat API', () => {
  beforeEach(() => jest.clearAllMocks());

  describe('GET /api/cats', () => {
    it('returns paginated cat list', async () => {
      // listCats runs Promise.all([catsQuery, countQuery]) — mocks are consumed in invocation order
      mockQuery
        .mockResolvedValueOnce({
          rows: [
            { id: 'uuid-1', name: 'Mittens', profile_photo_id: null, created_at: new Date(), updated_at: new Date() },
            { id: 'uuid-2', name: 'Whiskers', profile_photo_id: null, created_at: new Date(), updated_at: new Date() },
          ],
          rowCount: 2,
        } as any)
        .mockResolvedValueOnce({ rows: [{ count: '2' }], rowCount: 1 } as any);

      const res = await request(app).get('/api/cats');
      expect(res.status).toBe(200);
      expect(res.body.cats).toHaveLength(2);
      expect(res.body.total).toBe(2);
    });
  });

  describe('POST /api/cats', () => {
    it('creates a cat and returns 201', async () => {
      const newCat = { id: 'uuid-3', name: 'Luna', profile_photo_id: null, created_at: new Date(), updated_at: new Date() };
      mockQuery.mockResolvedValueOnce({ rows: [newCat], rowCount: 1 } as any);

      const res = await request(app).post('/api/cats').send({ name: 'Luna' });
      expect(res.status).toBe(201);
      expect(res.body.name).toBe('Luna');
    });

    it('rejects name longer than 100 chars with 400', async () => {
      const res = await request(app).post('/api/cats').send({ name: 'a'.repeat(101) });
      expect(res.status).toBe(400);
    });
  });

  describe('GET /api/cats/:id', () => {
    it('returns 404 for unknown cat', async () => {
      mockQuery
        .mockResolvedValueOnce({ rows: [], rowCount: 0 } as any)
        .mockResolvedValueOnce({ rows: [], rowCount: 0 } as any);

      const res = await request(app).get('/api/cats/nonexistent-id');
      expect(res.status).toBe(404);
    });
  });

  describe('GET /api/cats/search', () => {
    it('returns matching cats', async () => {
      mockQuery.mockResolvedValueOnce({
        rows: [{ id: 'uuid-1', name: 'Mittens', profile_photo_id: null, created_at: new Date(), updated_at: new Date() }],
        rowCount: 1,
      } as any);

      const res = await request(app).get('/api/cats/search?q=mitt');
      expect(res.status).toBe(200);
      expect(res.body[0].name).toBe('Mittens');
    });
  });

  describe('DELETE /api/cats/:id', () => {
    it('returns 204 on success', async () => {
      mockQuery.mockResolvedValueOnce({ rows: [{ id: 'uuid-1' }], rowCount: 1 } as any);
      const res = await request(app).delete('/api/cats/uuid-1');
      expect(res.status).toBe(204);
    });

    it('returns 404 when cat not found', async () => {
      mockQuery.mockResolvedValueOnce({ rows: [], rowCount: 0 } as any);
      const res = await request(app).delete('/api/cats/nonexistent');
      expect(res.status).toBe(404);
    });
  });
});
