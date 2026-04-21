import express, { Request, Response, NextFunction } from 'express';
import cors from 'cors';
import dotenv from 'dotenv';
dotenv.config({ path: 'backend/.env' });

import requestLogger from './middleware/requestLogger';
import errorHandler from './middleware/errorHandler';
import catsRouter from './routes/cats';
import encountersRouter from './routes/encounters';
import photosRouter from './routes/photos';
import { listEncountersByCat } from './controllers/encountersController';

const app = express();

app.use(cors());
app.use(express.json());
app.use(requestLogger);

app.get('/api/health', (_req: Request, res: Response) => {
  res.json({ status: 'ok', timestamp: new Date() });
});

app.use('/api/cats', catsRouter);
app.use('/api/encounters', encountersRouter);
app.use('/api/photos', photosRouter);
app.get('/api/cats/:catId/encounters', listEncountersByCat);

// 404 handler for unmatched routes
app.use((_req: Request, res: Response, _next: NextFunction) => {
  res.status(404).json({ error: 'Not Found' });
});

// Error handler must be last
app.use(errorHandler);

export default app;
