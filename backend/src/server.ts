import app from './app';
import { runMigrations } from './db/migrate';
import { logger } from './utils/logger';

const PORT = process.env.PORT || 3000;

process.on('SIGTERM', () => {
  logger.info('SIGTERM received, shutting down gracefully');
  process.exit(0);
});

runMigrations()
  .then(() => {
    app.listen(PORT, () => {
      logger.info(`Server running on port ${PORT}`);
    });
  })
  .catch((err: unknown) => {
    logger.error('Failed to run migrations:', err);
    process.exit(1);
  });
