export interface Cat {
  id: string;
  name: string | null;
  profile_photo_id: string | null;
  created_at: Date;
  updated_at: Date;
}

export interface Encounter {
  id: string;
  cat_id: string;
  location_lat: number | null;
  location_lng: number | null;
  location_accuracy_meters: number | null;
  timestamp: Date;
  notes: string | null;
  created_at: Date;
}

export interface Photo {
  id: string;
  encounter_id: string | null;
  cat_id: string | null;
  file_path: string;
  thumbnail_path: string;
  created_at: Date;
}
