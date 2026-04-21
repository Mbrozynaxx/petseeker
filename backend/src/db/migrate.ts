import { initSchema } from './init';

async function runMigrations(): Promise<void> {
  await initSchema();
  console.log('Migrations complete');
}

export { runMigrations };
