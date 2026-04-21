import request from 'supertest';

jest.mock('../db/connection', () => ({ query: jest.fn() }));

import app from '../app';
import { query } from '../db/connection';

const mockQuery = query as jest.MockedFunction<typeof query>;

// Use a real UUID so express-validator's isUUID() accepts it
const CAT_UUID = 'a1b2c3d4-e5f6-7890-abcd-ef1234567890';

describe('Encounter API', () => {
  beforeEach(() => jest.clearAllMocks());

  describe('POST /api/encounters', () => {
    it('creates encounter and returns 201', async () => {
      const enc = {
        id: 'enc-uuid-1',
        cat_id: CAT_UUID,
        location_lat: 52.23,
        location_lng: 21.01,
        location_accuracy_meters: 10,
        timestamp: new Date(),
        notes: 'friendly cat',
        created_at: new Date(),
      };
      mockQuery.mockResolvedValueOnce({ rows: [enc], rowCount: 1 } as any);

      const res = await request(app).post('/api/encounters').send({
        cat_id: CAT_UUID,
        location_lat: 52.23,
        location_lng: 21.01,
        notes: 'friendly cat',
      });
      expect(res.status).toBe(201);
      expect(res.body.cat_id).toBe(CAT_UUID);
    });

    it('rejects missing cat_id with 400', async () => {
      const res = await request(app).post('/api/encounters').send({ notes: 'no cat' });
      expect(res.status).toBe(400);
    });

    it('rejects invalid lat/lng with 400', async () => {
      const res = await request(app).post('/api/encounters').send({
        cat_id: CAT_UUID,
        location_lat: 999,
        location_lng: 21.01,
      });
      expect(res.status).toBe(400);
    });
  });

  describe('GET /api/encounters/:id', () => {
    it('returns 404 for unknown encounter', async () => {
      mockQuery
        .mockResolvedValueOnce({ rows: [], rowCount: 0 } as any)
        .mockResolvedValueOnce({ rows: [], rowCount: 0 } as any);
      const res = await request(app).get('/api/encounters/nonexistent');
      expect(res.status).toBe(404);
    });
  });
});
