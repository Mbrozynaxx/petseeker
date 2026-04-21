# API Reference

Base URL: `https://your-app.onrender.com/api` (configure in `NetworkConfig.kt` for Android)

All request and response bodies are JSON unless noted. UUIDs are v4.

---

## Health

### GET /api/health

Returns server status.

**Response 200**
```json
{ "status": "ok", "timestamp": "2024-01-15T10:30:00.000Z" }
```

---

## Cats

### GET /api/cats

List all cats, ordered by most-recently-seen first, with pagination.

**Query params**

| Param   | Type    | Default | Max | Description       |
|---------|---------|---------|-----|-------------------|
| `page`  | integer | 1       | —   | Page number       |
| `limit` | integer | 20      | 100 | Results per page  |

**Response 200**
```json
{
  "cats": [
    {
      "id": "550e8400-e29b-41d4-a716-446655440000",
      "name": "Mittens",
      "profile_photo_id": "a1b2c3d4-...",
      "created_at": "2024-01-10T08:00:00.000Z",
      "updated_at": "2024-01-14T12:00:00.000Z"
    }
  ],
  "total": 42,
  "page": 1,
  "limit": 20
}
```

---

### POST /api/cats

Create a new cat. All fields are optional.

**Request body**
```json
{
  "name": "Mittens",
  "profile_photo_id": "a1b2c3d4-e29b-41d4-a716-446655440001"
}
```

| Field              | Type   | Constraints                  |
|--------------------|--------|------------------------------|
| `name`             | string | optional, max 100 characters |
| `profile_photo_id` | UUID   | optional, must exist in photos |

**Response 201** — returns the created cat object.

**Response 400**
```json
{ "errors": [{ "msg": "name must be a string with max 100 characters", "path": "name" }] }
```

---

### GET /api/cats/search?q=

Search cats by name (case-insensitive substring match). Returns all matches, not paginated.

**Query params**

| Param | Type   | Description                                |
|-------|--------|--------------------------------------------|
| `q`   | string | Search term; omit or leave empty to list all |

**Response 200**
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "name": "Mittens",
    "profile_photo_id": null,
    "created_at": "2024-01-10T08:00:00.000Z",
    "updated_at": "2024-01-10T08:00:00.000Z"
  }
]
```

**Example**
```
GET /api/cats/search?q=mitt
```

---

### GET /api/cats/:id

Get a single cat with its 5 most recent encounters.

**Response 200**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "name": "Mittens",
  "profile_photo_id": null,
  "created_at": "2024-01-10T08:00:00.000Z",
  "updated_at": "2024-01-14T12:00:00.000Z",
  "recent_encounters": [
    {
      "id": "cccc-...",
      "cat_id": "550e8400-...",
      "location_lat": 52.2297,
      "location_lng": 21.0122,
      "location_accuracy_meters": 5.0,
      "timestamp": "2024-01-14T09:00:00.000Z",
      "notes": "Near the market stall",
      "created_at": "2024-01-14T09:01:00.000Z"
    }
  ]
}
```

**Response 404**
```json
{ "error": "Cat not found" }
```

---

### PUT /api/cats/:id

Update a cat. Only supplied fields are changed (COALESCE update — omitting a field leaves it unchanged).

**Request body** — same fields as POST, all optional.

**Response 200** — returns the updated cat object.

**Response 404** `{ "error": "Cat not found" }`

---

### DELETE /api/cats/:id

Delete a cat. Cascades to encounters and photos.

**Response 204** — no body.

**Response 404** `{ "error": "Cat not found" }`

---

## Cat Encounters (nested)

### GET /api/cats/:id/encounters

List all encounters for a specific cat, newest first. Includes a `photo_count` field per encounter.

**Response 200**
```json
[
  {
    "id": "cccc-...",
    "cat_id": "550e8400-...",
    "location_lat": 52.2297,
    "location_lng": 21.0122,
    "location_accuracy_meters": 5.0,
    "timestamp": "2024-01-14T09:00:00.000Z",
    "notes": "Near the market stall",
    "created_at": "2024-01-14T09:01:00.000Z",
    "photo_count": "3"
  }
]
```

---

## Encounters

### GET /api/encounters

List all encounters, newest first, with pagination.

**Query params**

| Param   | Type    | Default | Max | Description      |
|---------|---------|---------|-----|------------------|
| `page`  | integer | 1       | —   | Page number      |
| `limit` | integer | 20      | 100 | Results per page |

**Response 200**
```json
{
  "encounters": [ { "id": "...", "cat_id": "...", "..." : "..." } ],
  "total": 128,
  "page": 1,
  "limit": 20
}
```

---

### POST /api/encounters

Create a new encounter.

**Request body**
```json
{
  "cat_id": "550e8400-e29b-41d4-a716-446655440000",
  "location_lat": 52.2297,
  "location_lng": 21.0122,
  "location_accuracy_meters": 5.0,
  "notes": "Eating near the bins",
  "timestamp": "2024-01-15T09:00:00Z"
}
```

| Field                      | Type    | Constraints                                           |
|----------------------------|---------|-------------------------------------------------------|
| `cat_id`                   | UUID    | **required**                                          |
| `location_lat`             | number  | optional, -90 to 90                                   |
| `location_lng`             | number  | optional, -180 to 180                                 |
| `location_accuracy_meters` | number  | optional                                              |
| `notes`                    | string  | optional, max 2000 characters                         |
| `timestamp`                | string  | optional, ISO 8601; defaults to server time if omitted |

**Response 201** — returns the created encounter object.

**Response 400**
```json
{ "errors": [{ "msg": "cat_id is required and must be a valid UUID", "path": "cat_id" }] }
```

---

### GET /api/encounters/:id

Get a single encounter with all its photos.

**Response 200**
```json
{
  "id": "cccc-...",
  "cat_id": "550e8400-...",
  "location_lat": 52.2297,
  "location_lng": 21.0122,
  "location_accuracy_meters": 5.0,
  "timestamp": "2024-01-15T09:00:00.000Z",
  "notes": "Eating near the bins",
  "created_at": "2024-01-15T09:01:00.000Z",
  "photos": [
    {
      "id": "pppp-...",
      "encounter_id": "cccc-...",
      "cat_id": "550e8400-...",
      "file_path": "/uploads/...",
      "thumbnail_path": "/uploads/thumbs/...",
      "created_at": "2024-01-15T09:02:00.000Z"
    }
  ]
}
```

**Response 404** `{ "error": "Encounter not found" }`

---

### PUT /api/encounters/:id

Update an encounter. `cat_id` cannot be changed. Only supplied fields are updated.

**Request body**

| Field                      | Type   | Constraints                    |
|----------------------------|--------|--------------------------------|
| `location_lat`             | number | optional, -90 to 90            |
| `location_lng`             | number | optional, -180 to 180          |
| `location_accuracy_meters` | number | optional                       |
| `notes`                    | string | optional, max 2000 characters  |
| `timestamp`                | string | optional, ISO 8601             |

Note: sending `cat_id` returns 400 (`cat_id cannot be updated`).

**Response 200** — returns the updated encounter object.

**Response 404** `{ "error": "Encounter not found" }`

---

### DELETE /api/encounters/:id

Delete an encounter. Cascades to photos.

**Response 204** — no body.

**Response 404** `{ "error": "Encounter not found" }`

---

## Photos

### POST /api/photos

Upload a photo. Request must be `multipart/form-data`.

**Form fields**

| Field          | Type   | Description                                                |
|----------------|--------|------------------------------------------------------------|
| `photo`        | file   | **required** — JPEG, PNG, or WebP; max 10 MB              |
| `encounter_id` | UUID   | optional (at least one of `encounter_id` / `cat_id` required) |
| `cat_id`       | UUID   | optional (at least one of `encounter_id` / `cat_id` required) |

The server generates a thumbnail automatically.

**Example request**
```
POST /api/photos
Content-Type: multipart/form-data

--boundary
Content-Disposition: form-data; name="photo"; filename="cat.jpg"
Content-Type: image/jpeg

<binary data>
--boundary
Content-Disposition: form-data; name="cat_id"

550e8400-e29b-41d4-a716-446655440000
--boundary--
```

**Response 201**
```json
{
  "id": "pppp-...",
  "encounter_id": null,
  "cat_id": "550e8400-...",
  "file_path": "/uploads/abc123.jpg",
  "thumbnail_path": "/uploads/thumbs/abc123.jpg",
  "created_at": "2024-01-15T09:02:00.000Z"
}
```

**Response 400**
```json
{ "error": "No photo file provided" }
{ "error": "At least one of encounter_id or cat_id is required" }
```

---

### GET /api/photos/:id

Serve the full-size image file.

**Response 200** — binary image (Content-Type matches original upload).

**Response 404** `{ "error": "Photo not found" }`

---

### GET /api/photos/:id/thumbnail

Serve the thumbnail image.

**Response 200** — binary image.

**Response 404** `{ "error": "Photo not found" }`

---

### DELETE /api/photos/:id

Delete a photo record and remove files from disk.

**Response 204** — no body.

**Response 404** `{ "error": "Photo not found" }`

---

## Error responses

All errors follow the same shape:

```json
{ "error": "Human-readable message" }
```

Validation errors (400) return:

```json
{ "errors": [{ "type": "field", "msg": "...", "path": "fieldName", "location": "body" }] }
```

Unmatched routes return 404 `{ "error": "Not Found" }`.
