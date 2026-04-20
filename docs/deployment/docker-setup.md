# Docker Setup Guide

## Prerequisites

- Docker Desktop installed
- Docker Compose installed

## Quick Start

### 1. Clone and Configure

```bash
cd inventory-management-system

# Create .env file for Docker Compose
echo "JWT_SECRET=YourSecureSecretKeyHere" > .env
```

### 2. Start All Services

```bash
# Start backend, frontend, and database
docker-compose up -d

# View logs
docker-compose logs -f

# Stop all services
docker-compose down
```

### 3. Access Services

- **Frontend:** http://localhost:3000
- **Backend API:** http://localhost:8080
- **PostgreSQL:** localhost:5432

### 4. Default Credentials

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@inventory.com | admin123 |
| Staff | staff@inventory.com | staff123 |

---

## Individual Service Commands

### Start only backend
```bash
docker-compose up -d backend
```

### Start only database
```bash
docker-compose up -d postgres
```

### Start frontend in dev mode
```bash
docker-compose --profile dev up -d frontend
```

---

## Database Management

### View database logs
```bash
docker-compose logs postgres
```

### Connect to database
```bash
docker exec -it inventory-postgres psql -U postgres -d inventory_db
```

### Backup database
```bash
docker exec inventory-postgres pg_dump -U postgres inventory_db > backup.sql
```

### Restore database
```bash
docker exec -i inventory-postgres psql -U postgres -d inventory_db < backup.sql
```

---

## Troubleshooting

### Container won't start
```bash
# Check logs
docker-compose logs <service-name>

# Restart service
docker-compose restart <service-name>
```

### Database connection issues
```bash
# Check if database is ready
docker-compose exec postgres pg_isready
```

### Reset everything
```bash
# Stop and remove all containers and volumes
docker-compose down -v

# Start fresh
docker-compose up -d
```

---

## Production Deployment

### Build production images
```bash
docker-compose build --no-cache
```

### Deploy with production profile
```bash
docker-compose -f docker-compose.yml up -d
```

### Environment variables for production
```bash
DATABASE_URL=jdbc:postgresql://your-db-host:5432/inventory_db
DATABASE_USERNAME=your-username
DATABASE_PASSWORD=your-password
JWT_SECRET=your-very-secure-secret-key
SERVER_PORT=8080
```
