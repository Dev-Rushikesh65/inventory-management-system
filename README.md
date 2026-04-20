# Inventory Management System

A full-stack web application for managing inventory, quotations, orders, and stock movements for small and medium businesses.

## Tech Stack

### Backend
- Java 17+
- Spring Boot 3.2.4
- Spring Security (JWT Authentication)
- Spring Data JPA
- PostgreSQL / MySQL
- Maven
- Lombok
- MapStruct
- iText PDF / Apache Commons CSV

### Frontend
- React 18+
- React Router v6
- Axios
- Context API
- CSS Modules

### DevOps
- Docker & Docker Compose
- GitHub Actions (CI/CD)

## Project Structure

```
inventory-management-system/
├── backend/                 # Spring Boot application
├── frontend/                # React application
├── database/                # SQL scripts
├── docs/                    # Documentation
├── docker-compose.yml       # Multi-container setup
└── PROJECT_STRUCTURE.md     # Detailed structure
```

## Quick Start

### Prerequisites
- Java 17+
- Node.js 18+
- PostgreSQL 15+ (or Docker)
- Maven 3.8+

### Using Docker Compose (Recommended)

```bash
# Start all services
docker-compose up -d

# Access services
# Backend: http://localhost:8080
# Frontend: http://localhost:3000
# PostgreSQL: localhost:5432

# Stop all services
docker-compose down
```

### Manual Setup

#### Backend

```bash
cd backend

# Configure database
# Edit src/main/resources/application.properties

# Build and run
mvn clean package
java -jar target/inventory-management-1.0.0.jar

# Or with Maven
mvn spring-boot:run
```

#### Frontend

```bash
cd frontend

# Install dependencies
npm install

# Start development server
npm start

# Build for production
npm run build
```

## API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/auth/login | User login |
| POST | /api/auth/register | User registration |
| POST | /api/auth/refresh | Refresh JWT token |

### Products
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/products | Get all products |
| GET | /api/products/{id} | Get product by ID |
| GET | /api/products/sku/{sku} | Get product by SKU |
| GET | /api/products/search?keyword= | Search products |
| GET | /api/products/low-stock | Get low stock products |
| POST | /api/products | Create product |
| PUT | /api/products/{id} | Update product |
| DELETE | /api/products/{id} | Delete product |

### Inventory
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/inventory | Get all inventory |
| GET | /api/inventory/{id} | Get product inventory |
| GET | /api/inventory/low-stock | Get low stock items |
| POST | /api/inventory/{id}/add | Add stock |
| POST | /api/inventory/{id}/remove | Remove stock |
| PUT | /api/inventory/{id}/update | Update stock quantity |

### Inquiries
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/inquiries | Get all inquiries |
| GET | /api/inquiries/{id} | Get inquiry by ID |
| POST | /api/inquiries | Create inquiry |
| PUT | /api/inquiries/{id} | Update inquiry |
| PATCH | /api/inquiries/{id}/status | Update status |
| DELETE | /api/inquiries/{id} | Delete inquiry |

### Quotations
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/quotations | Get all quotations |
| GET | /api/quotations/{id} | Get quotation by ID |
| POST | /api/quotations | Create quotation |
| PUT | /api/quotations/{id} | Update quotation |
| PATCH | /api/quotations/{id}/status | Update status |
| DELETE | /api/quotations/{id} | Delete quotation |

### Orders
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/orders | Get all orders |
| GET | /api/orders/{id} | Get order by ID |
| POST | /api/orders | Create order |
| POST | /api/orders/{quotationId}/from-quotation | Convert quotation to order |
| PUT | /api/orders/{id} | Update order |
| POST | /api/orders/{id}/complete | Complete order |

### Reports
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/reports/inventory-value | Inventory value report |
| GET | /api/reports/low-stock | Low stock report |
| GET | /api/reports/stock-movements | Stock movement report |
| GET | /api/reports/order-summary | Order summary report |
| GET | /api/reports/export/* | Export reports (CSV/PDF) |

## Default Credentials

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@inventory.com | admin123 |
| Staff | staff@inventory.com | staff123 |

**Note:** Change these credentials in production!

## Environment Variables

### Backend
```properties
DATABASE_URL=jdbc:postgresql://localhost:5432/inventory_db
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=postgres
JWT_SECRET=your-secret-key-here
SERVER_PORT=8080
```

### Frontend
```properties
REACT_APP_API_URL=http://localhost:8080/api
```

## Development

### Running Tests

```bash
# Backend tests
cd backend
mvn test

# Frontend tests
cd frontend
npm test
```

### Code Style

- Backend: Follow Google Java Style Guide
- Frontend: ESLint with React recommended config

## License

MIT License

## Support

For issues and feature requests, please create an issue in the repository.
