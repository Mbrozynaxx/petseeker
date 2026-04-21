import { Router, Request, Response, NextFunction } from 'express';
import { body, validationResult } from 'express-validator';
import {
  createEncounter,
  listEncounters,
  getEncounter,
  updateEncounter,
  deleteEncounter,
} from '../controllers/encountersController';

const router = Router();

function handleValidation(req: Request, res: Response, next: NextFunction): void {
  const errors = validationResult(req);
  if (!errors.isEmpty()) {
    res.status(400).json({ errors: errors.array() });
    return;
  }
  next();
}

const postValidation = [
  body('cat_id').isUUID().withMessage('cat_id is required and must be a valid UUID'),
  body('location_lat')
    .optional()
    .isFloat({ min: -90, max: 90 })
    .withMessage('location_lat must be a number between -90 and 90'),
  body('location_lng')
    .optional()
    .isFloat({ min: -180, max: 180 })
    .withMessage('location_lng must be a number between -180 and 180'),
  body('notes')
    .optional()
    .isString()
    .isLength({ max: 2000 })
    .withMessage('notes must be a string with max 2000 characters'),
  body('timestamp')
    .optional()
    .isISO8601()
    .withMessage('timestamp must be a valid ISO 8601 date string'),
];

const putValidation = [
  body('cat_id').not().exists().withMessage('cat_id cannot be updated'),
  body('location_lat')
    .optional()
    .isFloat({ min: -90, max: 90 })
    .withMessage('location_lat must be a number between -90 and 90'),
  body('location_lng')
    .optional()
    .isFloat({ min: -180, max: 180 })
    .withMessage('location_lng must be a number between -180 and 180'),
  body('notes')
    .optional()
    .isString()
    .isLength({ max: 2000 })
    .withMessage('notes must be a string with max 2000 characters'),
  body('timestamp')
    .optional()
    .isISO8601()
    .withMessage('timestamp must be a valid ISO 8601 date string'),
];

router.get('/', listEncounters);

router.post('/', postValidation, handleValidation, createEncounter);

router.get('/:id', getEncounter);

router.put('/:id', putValidation, handleValidation, updateEncounter);

router.delete('/:id', deleteEncounter);

export default router;
