import { Router } from 'express';
import { uploadSingle } from '../middleware/upload';
import {
  uploadPhoto,
  servePhoto,
  serveThumbnail,
  deletePhoto,
} from '../controllers/photosController';

const router = Router();

router.post('/', uploadSingle, uploadPhoto);
router.get('/:id', servePhoto);
router.get('/:id/thumbnail', serveThumbnail);
router.delete('/:id', deletePhoto);

export default router;
