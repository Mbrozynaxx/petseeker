import multer from 'multer';

const MAX_SIZE_BYTES = 10 * 1024 * 1024;

const upload = multer({
  storage: multer.memoryStorage(),
  limits: { fileSize: MAX_SIZE_BYTES },
  fileFilter: (_req, file, cb) => {
    const allowed = ['image/jpeg', 'image/png', 'image/webp'];
    if (allowed.includes(file.mimetype)) {
      cb(null, true);
    } else {
      const err = Object.assign(new Error('Only jpg, png, webp images allowed'), { status: 400 });
      cb(err as unknown as null, false);
    }
  },
});

export const uploadSingle = upload.single('photo');
