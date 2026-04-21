import { Router, Request, Response, NextFunction } from 'express';
import { body, query, validationResult } from 'express-validator';
import {
  createCat,
  listCats,
  getCat,
  updateCat,
  deleteCat,
  searchCats,
} from '../controllers/catsController';

const router = Router();

const nameValidation = body('name')
  .optional()
  .isString()
  .isLength({ max: 100 })
  .withMessage('name must be a string with max 100 characters');

const profilePhotoValidation = body('profile_photo_id')
  .optional()
  .isUUID()
  .withMessage('profile_photo_id must be a valid UUID');

function handleValidation(req: Request, res: Response, next: NextFunction): void {
  const errors = validationResult(req);
  if (!errors.isEmpty()) {
    res.status(400).json({ errors: errors.array() });
    return;
  }
  next();
}

// GET /search must come before /:id
router.get('/search', query('q').optional().isString(), searchCats);

router.get('/', listCats);

router.post(
  '/',
  [nameValidation, profilePhotoValidation],
  handleValidation,
  createCat
);

router.get('/:id', getCat);

router.put(
  '/:id',
  [nameValidation, profilePhotoValidation],
  handleValidation,
  updateCat
);

router.delete('/:id', deleteCat);

export default router;
