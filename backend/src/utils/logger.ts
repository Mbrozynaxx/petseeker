const isProduction = process.env.NODE_ENV === 'production';

export const logger = {
  info: (message: string, data?: Record<string, unknown>) => {
    if (isProduction) {
      console.log(JSON.stringify({ level: 'info', message, ...data, timestamp: new Date().toISOString() }));
    } else {
      console.log(`[INFO] ${message}`, data ?? '');
    }
  },
  error: (message: string, error?: unknown) => {
    if (isProduction) {
      console.error(JSON.stringify({
        level: 'error', message,
        error: error instanceof Error ? { message: error.message, stack: error.stack } : error,
        timestamp: new Date().toISOString()
      }));
    } else {
      console.error(`[ERROR] ${message}`, error ?? '');
    }
  },
  warn: (message: string, data?: Record<string, unknown>) => {
    if (isProduction) {
      console.warn(JSON.stringify({ level: 'warn', message, ...data, timestamp: new Date().toISOString() }));
    } else {
      console.warn(`[WARN] ${message}`, data ?? '');
    }
  },
};
