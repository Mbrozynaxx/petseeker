import app from './app';
import { runMigrations } from './db/migrate';

const PORT = process.env.PORT || 3000;

runMigrations()
  .then(() => {
    app.listen(PORT, () => {
      console.log(`Server running on port ${PORT}`);
    });
  })
  .catch((err: unknown) => {
    console.error('Failed to run migrations:', err);
    process.exit(1);
  });
