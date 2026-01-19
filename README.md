# TutorialT - Modular Monolithic Application

A production-ready, modular monolithic application with Spring Boot backend and Angular frontend for video processing and management.

## Architecture

### Backend (Spring Boot 3.x)
- **Modular Monolithic Architecture** with the following modules:
  - `user` - User management
  - `video` - Video upload and management
  - `processing` - Video processing jobs
  - `ai` - AI analysis operations
  - `voice` - Voice recording management
  - `rendering` - Video rendering jobs
  - `storage` - MinIO integration for file storage
  - `audit` - Audit logging

### Frontend (Angular 17)
- **Modular Structure**:
  - `core` - Core services and components
  - `shared` - Shared models and utilities
  - `features` - Feature modules (upload, status, preview)

## Tech Stack

### Backend
- Spring Boot 3.2.0
- Java 17+
- Gradle 8.5
- PostgreSQL (production)
- H2 Database (development)
- Flyway (database migrations)
- MinIO (object storage)
- Spring Data JPA
- Spring WebFlux (async processing)

### Frontend
- Angular 17
- TypeScript 5.2
- RxJS
- Reactive Forms

## Prerequisites

- Java 17 or higher
- Node.js 18+ and npm
- PostgreSQL (for production)
- MinIO server (for file storage)
- Gradle 8.5+

## Setup Instructions

### 1. Backend Setup

#### Start MinIO (Docker)
```bash
docker run -d \
  -p 9000:9000 \
  -p 9001:9001 \
  --name minio \
  -e "MINIO_ROOT_USER=minioadmin" \
  -e "MINIO_ROOT_PASSWORD=minioadmin" \
  minio/minio server /data --console-address ":9001"
```

Access MinIO Console at: http://localhost:9001
- Username: `minioadmin`
- Password: `minioadmin`

#### Configure Database

**For Development (H2 - already configured):**
- H2 console: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:tutorialt_dev`
- Username: `sa`
- Password: (empty)

**For Production (PostgreSQL):**
1. Create database:
```sql
CREATE DATABASE tutorialt_prod;
```

2. Update `application-prod.properties` with your PostgreSQL credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tutorialt_prod
spring.datasource.username=your_username
spring.datasource.password=your_password
```

#### Build and Run Backend

```bash
cd backend

# Build the project
./gradlew build

# Run the application (development with H2)
./gradlew bootRun

# Or run with production profile
./gradlew bootRun --args='--spring.profiles.active=prod'
```

Backend will be available at: http://localhost:8080

#### Verify Backend
```bash
curl http://localhost:8080/api/health
# Expected response: {"status":"OK"}
```

### 2. Frontend Setup

```bash
cd frontend

# Install dependencies
npm install

# Start development server
npm start
```

Frontend will be available at: http://localhost:4200

### 3. Verify Integration

1. Open http://localhost:4200 in your browser
2. Navigate to the "Upload" page
3. Check the "Backend Connection" section - it should show "✓ Backend is connected"
4. Upload a test video file
5. Navigate to "Status" page to see the uploaded video
6. Navigate to "Preview" page to preview video details

## API Endpoints

### Health Check
- `GET /api/health` - Returns backend health status

### Users
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Videos
- `GET /api/videos` - Get all videos
- `GET /api/videos/{id}` - Get video by ID
- `GET /api/videos/user/{userId}` - Get videos by user ID
- `GET /api/videos/status/{status}` - Get videos by status
- `POST /api/videos/upload` - Upload video (multipart/form-data)
- `PUT /api/videos/{id}` - Update video
- `DELETE /api/videos/{id}` - Delete video

### Processing
- `GET /api/processing` - Get all processing jobs
- `GET /api/processing/{id}` - Get job by ID
- `GET /api/processing/video/{videoId}` - Get jobs by video ID
- `POST /api/processing` - Create processing job

### Other Modules
- `GET /api/ai` - AI analyses
- `GET /api/voice` - Voice recordings
- `GET /api/rendering` - Render jobs
- `GET /api/audit` - Audit logs

## Database Migrations

Flyway migrations are located in `backend/src/main/resources/db/migration/`

The initial migration `V1__Initial_schema.sql` creates all necessary tables for:
- Users
- Videos
- Processing Jobs
- AI Analyses
- Voice Recordings
- Render Jobs
- Storage Objects
- Audit Logs

## Configuration

### Backend Configuration

**Development (`application.properties`):**
- H2 in-memory database
- MinIO: http://localhost:9000
- CORS: http://localhost:4200

**Production (`application-prod.properties`):**
- PostgreSQL database
- Environment variables for sensitive data
- Configurable CORS origins

### Frontend Configuration

**Development (`src/environments/environment.ts`):**
- API URL: http://localhost:8080/api

**Production (`src/environments/environment.prod.ts`):**
- API URL: Configure based on your deployment

## Project Structure

```
TutorialT/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/tutorialt/
│   │   │   │   ├── config/          # Configuration classes
│   │   │   │   ├── exception/       # Exception handling
│   │   │   │   ├── controller/      # Health controller
│   │   │   │   ├── user/            # User module
│   │   │   │   ├── video/           # Video module
│   │   │   │   ├── processing/      # Processing module
│   │   │   │   ├── ai/              # AI module
│   │   │   │   ├── voice/           # Voice module
│   │   │   │   ├── rendering/       # Rendering module
│   │   │   │   ├── storage/         # Storage module
│   │   │   │   └── audit/           # Audit module
│   │   │   └── resources/
│   │   │       ├── db/migration/    # Flyway migrations
│   │   │       └── application*.properties
│   │   └── test/
│   ├── build.gradle
│   └── settings.gradle
├── frontend/
│   ├── src/
│   │   ├── app/
│   │   │   ├── core/                # Core services and components
│   │   │   ├── shared/              # Shared models
│   │   │   ├── features/            # Feature modules
│   │   │   │   ├── upload/
│   │   │   │   ├── status/
│   │   │   │   └── preview/
│   │   │   ├── app.component.ts
│   │   │   └── app.routes.ts
│   │   ├── environments/
│   │   └── styles.css
│   ├── angular.json
│   ├── package.json
│   └── tsconfig.json
└── README.md
```

## Development

### Running Tests

**Backend:**
```bash
cd backend
./gradlew test
```

**Frontend:**
```bash
cd frontend
npm test
```

### Building for Production

**Backend:**
```bash
cd backend
./gradlew build
# JAR file will be in backend/build/libs/
```

**Frontend:**
```bash
cd frontend
npm run build
# Production build will be in frontend/dist/tutorialt-frontend/
```

## Troubleshooting

### Backend Issues

1. **MinIO Connection Failed:**
   - Ensure MinIO is running: `docker ps | grep minio`
   - Check MinIO URL in `application.properties`
   - Verify MinIO credentials

2. **Database Connection Failed:**
   - For H2: Check if port 8080 is available
   - For PostgreSQL: Verify database exists and credentials are correct

3. **CORS Errors:**
   - Verify CORS configuration in `CorsConfig.java`
   - Check `cors.allowed-origins` in `application.properties`

### Frontend Issues

1. **API Connection Failed:**
   - Verify backend is running on http://localhost:8080
   - Check `environment.ts` API URL
   - Check browser console for CORS errors

2. **Build Errors:**
   - Run `npm install` to ensure all dependencies are installed
   - Clear `node_modules` and reinstall if needed

## Next Steps

This project is ready for expansion with:
- Video processing pipeline implementation
- AI analysis integration
- Voice processing
- Video rendering
- User authentication and authorization
- Advanced error handling
- Unit and integration tests
- Docker containerization
- CI/CD pipeline

## License

This project is provided as-is for educational and development purposes.
