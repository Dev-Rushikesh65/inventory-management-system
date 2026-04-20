# Inventory Management System - File Structure

## Project Overview
Full-stack SaaS application with React frontend, Spring Boot backend, and PostgreSQL/MySQL database.

---

## Directory Structure

```
inventory-management-system/
├── backend/                          # Spring Boot Application
│   ├── src/main/java/com/inventory/
│   │   ├── InventoryApplication.java
│   │   ├── config/
│   │   │   ├── SecurityConfig.java          # JWT security configuration
│   │   │   ├── CorsConfig.java              # CORS settings
│   │   │   ├── WebConfig.java               # Web MVC configuration
│   │   │   └── OpenApiConfig.java           # Swagger/OpenAPI documentation
│   │   │
│   │   ├── entity/                  # JPA Entities (Database tables)
│   │   │   ├── User.java                    # id, name, email, password, role
│   │   │   ├── Product.java                 # id, name, sku, price, quantity, category
│   │   │   ├── Inquiry.java                 # id, customerName, message, status, createdAt
│   │   │   ├── Quotation.java               # id, customerName, total, status, createdAt
│   │   │   ├── QuotationItem.java           # id, quotationId, productId, quantity, price
│   │   │   ├── Order.java                   # id, quotationId, total, status, createdAt
│   │   │   ├── OrderItem.java               # id, orderId, productId, quantity, price
│   │   │   └── StockMovement.java           # id, productId, type(IN/OUT), quantity, note
│   │   │
│   │   ├── repository/              # JPA Repositories (Data access layer)
│   │   │   ├── UserRepository.java
│   │   │   ├── ProductRepository.java
│   │   │   ├── InquiryRepository.java
│   │   │   ├── QuotationRepository.java
│   │   │   ├── QuotationItemRepository.java
│   │   │   ├── OrderRepository.java
│   │   │   ├── OrderItemRepository.java
│   │   │   └── StockMovementRepository.java
│   │   │
│   │   ├── dto/                     # Data Transfer Objects
│   │   │   ├── request/
│   │   │   │   ├── LoginRequest.java
│   │   │   │   ├── RegisterRequest.java
│   │   │   │   ├── ProductRequest.java
│   │   │   │   ├── InquiryRequest.java
│   │   │   │   ├── QuotationRequest.java
│   │   │   │   ├── QuotationItemRequest.java
│   │   │   │   └── OrderRequest.java
│   │   │   ├── response/
│   │   │   │   ├── AuthResponse.java
│   │   │   │   ├── ProductResponse.java
│   │   │   │   ├── InquiryResponse.java
│   │   │   │   ├── QuotationResponse.java
│   │   │   │   ├── OrderResponse.java
│   │   │   │   ├── StockMovementResponse.java
│   │   │   │   └── ReportResponse.java
│   │   │   └── ErrorResponse.java
│   │   │
│   │   ├── service/                 # Business Logic Layer
│   │   │   ├── AuthService.java               # User registration, login, JWT
│   │   │   ├── UserService.java               # User management
│   │   │   ├── ProductService.java            # Product CRUD operations
│   │   │   ├── InventoryService.java          # Stock tracking, adjustments
│   │   │   ├── InquiryService.java            # Inquiry management
│   │   │   ├── QuotationService.java          # Quotation creation, calculations
│   │   │   ├── OrderService.java              # Order processing, inventory update
│   │   │   ├── ReportService.java             # Report generation
│   │   │   └── StockMovementService.java      # Stock movement logging
│   │   │
│   │   ├── controller/              # REST API Controllers
│   │   │   ├── AuthController.java            # POST /api/auth/login, /register
│   │   │   ├── UserController.java            # CRUD /api/users
│   │   │   ├── ProductController.java         # CRUD /api/products
│   │   │   ├── InventoryController.java       # Stock /api/inventory/*
│   │   │   ├── InquiryController.java         # CRUD /api/inquiries
│   │   │   ├── QuotationController.java       # CRUD /api/quotations
│   │   │   ├── OrderController.java           # CRUD /api/orders
│   │   │   └── ReportController.java          # GET /api/reports/*
│   │   │
│   │   ├── security/                # Security Components
│   │   │   ├── JwtAuthenticationFilter.java   # JWT token filter
│   │   │   ├── JwtTokenProvider.java          # JWT generation/validation
│   │   │   ├── UserPrincipal.java             # Spring Security UserDetails
│   │   │   └── CustomUserDetailsService.java  # Custom user details service
│   │   │
│   │   ├── exception/               # Exception Handling
│   │   │   ├── GlobalExceptionHandler.java    # @ControllerAdvice
│   │   │   ├── ResourceNotFoundException.java
│   │   │   ├── AuthenticationException.java
│   │   │   ├── AuthorizationException.java
│   │   │   └── BusinessException.java
│   │   │
│   │   ├── util/                    # Utility Classes
│   │   │   ├── PasswordEncoder.java
│   │   │   ├── CsvExporter.java
│   │   │   └── PdfExporter.java
│   │   │
│   │   └── enums/                   # Enumerations
│   │       ├── Role.java                    # ADMIN, STAFF
│   │       ├── QuotationStatus.java         # DRAFT, SENT, APPROVED, REJECTED
│   │       ├── OrderStatus.java             # PENDING, PROCESSING, COMPLETED, CANCELLED
│   │       ├── InquiryStatus.java           # OPEN, IN_PROGRESS, CLOSED
│   │       └── StockMovementType.java       # IN, OUT
│   │
│   ├── src/main/resources/
│   │   ├── application.properties           # App configuration
│   │   ├── application-dev.properties       # Development settings
│   │   ├── application-prod.properties      # Production settings
│   │   └── db/migration/                    # Flyway migrations (optional)
│   │       └── V1__initial_schema.sql
│   │
│   ├── src/test/java/com/inventory/
│   │   ├── service/
│   │   │   ├── AuthServiceTest.java
│   │   │   ├── ProductServiceTest.java
│   │   │   ├── OrderServiceTest.java
│   │   │   └── QuotationServiceTest.java
│   │   ├── controller/
│   │   │   ├── AuthControllerTest.java
│   │   │   ├── ProductControllerTest.java
│   │   │   └── OrderControllerTest.java
│   │   └── repository/
│   │       └── ProductRepositoryTest.java
│   │
│   ├── pom.xml                              # Maven dependencies
│   └── Dockerfile                           # Backend containerization
│
├── frontend/                         # React Application
│   ├── public/
│   │   ├── index.html
│   │   ├── favicon.ico
│   │   └── manifest.json
│   │
│   ├── src/
│   │   ├── index.js                        # React entry point
│   │   ├── App.js                          # Main App component
│   │   ├── App.css
│   │   │
│   │   ├── components/                     # Reusable UI Components
│   │   │   ├── common/
│   │   │   │   ├── Button/
│   │   │   │   │   ├── Button.jsx
│   │   │   │   │   ├── Button.css
│   │   │   │   │   └── index.js
│   │   │   │   ├── Input/
│   │   │   │   │   ├── Input.jsx
│   │   │   │   │   ├── Input.css
│   │   │   │   │   └── index.js
│   │   │   │   ├── Select/
│   │   │   │   │   ├── Select.jsx
│   │   │   │   │   ├── Select.css
│   │   │   │   │   └── index.js
│   │   │   │   ├── Modal/
│   │   │   │   │   ├── Modal.jsx
│   │   │   │   │   ├── Modal.css
│   │   │   │   │   └── index.js
│   │   │   │   ├── Table/
│   │   │   │   │   ├── Table.jsx
│   │   │   │   │   ├── Table.css
│   │   │   │   │   └── index.js
│   │   │   │   ├── Pagination/
│   │   │   │   │   ├── Pagination.jsx
│   │   │   │   │   ├── Pagination.css
│   │   │   │   │   └── index.js
│   │   │   │   ├── SearchBar/
│   │   │   │   │   ├── SearchBar.jsx
│   │   │   │   │   ├── SearchBar.css
│   │   │   │   │   └── index.js
│   │   │   │   ├── Alert/
│   │   │   │   │   ├── Alert.jsx
│   │   │   │   │   ├── Alert.css
│   │   │   │   │   └── index.js
│   │   │   │   ├── Spinner/
│   │   │   │   │   ├── Spinner.jsx
│   │   │   │   │   ├── Spinner.css
│   │   │   │   │   └── index.js
│   │   │   │   └── Card/
│   │   │   │       ├── Card.jsx
│   │   │   │       ├── Card.css
│   │   │   │       └── index.js
│   │   │   │
│   │   │   ├── layout/
│   │   │   │   ├── Header/
│   │   │   │   │   ├── Header.jsx
│   │   │   │   │   ├── Header.css
│   │   │   │   │   └── index.js
│   │   │   │   ├── Sidebar/
│   │   │   │   │   ├── Sidebar.jsx
│   │   │   │   │   ├── Sidebar.css
│   │   │   │   │   └── index.js
│   │   │   │   ├── Footer/
│   │   │   │   │   ├── Footer.jsx
│   │   │   │   │   ├── Footer.css
│   │   │   │   │   └── index.js
│   │   │   │   └── MainLayout/
│   │   │   │       ├── MainLayout.jsx
│   │   │   │       ├── MainLayout.css
│   │   │   │       └── index.js
│   │   │   │
│   │   │   └── dashboard/
│   │   │       ├── StatsCard/
│   │   │       │   ├── StatsCard.jsx
│   │   │       │   ├── StatsCard.css
│   │   │       │   └── index.js
│   │   │       └── LowStockAlert/
│   │   │           ├── LowStockAlert.jsx
│   │   │           ├── LowStockAlert.css
│   │   │           └── index.js
│   │   │
│   │   ├── pages/                        # Page Components
│   │   │   ├── Login/
│   │   │   │   ├── Login.jsx
│   │   │   │   ├── Login.css
│   │   │   │   └── index.js
│   │   │   ├── Dashboard/
│   │   │   │   ├── Dashboard.jsx
│   │   │   │   ├── Dashboard.css
│   │   │   │   └── index.js
│   │   │   ├── Products/
│   │   │   │   ├── ProductList.jsx
│   │   │   │   ├── ProductForm.jsx
│   │   │   │   ├── ProductDetail.jsx
│   │   │   │   ├── Products.css
│   │   │   │   └── index.js
│   │   │   ├── Inventory/
│   │   │   │   ├── InventoryList.jsx
│   │   │   │   ├── StockAdjustment.jsx
│   │   │   │   ├── StockMovementLog.jsx
│   │   │   │   ├── Inventory.css
│   │   │   │   └── index.js
│   │   │   ├── Inquiries/
│   │   │   │   ├── InquiryList.jsx
│   │   │   │   ├── InquiryForm.jsx
│   │   │   │   ├── InquiryDetail.jsx
│   │   │   │   ├── Inquiries.css
│   │   │   │   └── index.js
│   │   │   ├── Quotations/
│   │   │   │   ├── QuotationList.jsx
│   │   │   │   ├── QuotationForm.jsx
│   │   │   │   ├── QuotationDetail.jsx
│   │   │   │   ├── Quotations.css
│   │   │   │   └── index.js
│   │   │   ├── Orders/
│   │   │   │   ├── OrderList.jsx
│   │   │   │   ├── OrderDetail.jsx
│   │   │   │   ├── OrderForm.jsx
│   │   │   │   ├── Orders.css
│   │   │   │   └── index.js
│   │   │   ├── Reports/
│   │   │   │   ├── InventoryReport.jsx
│   │   │   │   ├── LowStockReport.jsx
│   │   │   │   ├── StockMovementReport.jsx
│   │   │   │   ├── Reports.css
│   │   │   │   └── index.js
│   │   │   ├── Users/
│   │   │   │   ├── UserList.jsx
│   │   │   │   ├── UserForm.jsx
│   │   │   │   ├── Users.css
│   │   │   │   └── index.js
│   │   │   └── NotFound/
│   │   │       ├── NotFound.jsx
│   │   │       ├── NotFound.css
│   │   │       └── index.js
│   │   │
│   │   ├── services/                     # API Services
│   │   │   ├── api.js                    # Axios instance configuration
│   │   │   ├── authService.js
│   │   │   ├── productService.js
│   │   │   ├── inventoryService.js
│   │   │   ├── inquiryService.js
│   │   │   ├── quotationService.js
│   │   │   ├── orderService.js
│   │   │   ├── reportService.js
│   │   │   └── userService.js
│   │   │
│   │   ├── context/                      # React Context
│   │   │   ├── AuthContext.jsx           # Authentication state
│   │   │   └── AppContext.jsx            # Global app state
│   │   │
│   │   ├── hooks/                        # Custom Hooks
│   │   │   ├── useAuth.js
│   │   │   ├── useApi.js
│   │   │   ├── usePagination.js
│   │   │   └── useDebounce.js
│   │   │
│   │   ├── utils/                        # Utility Functions
│   │   │   ├── formatters.js             # Currency, date formatters
│   │   │   ├── validators.js             # Form validation
│   │   │   └── constants.js              # App constants
│   │   │
│   │   ├── routes/                       # Route Configuration
│   │   │   ├── AppRoutes.jsx
│   │   │   └── PrivateRoute.jsx
│   │   │
│   │   └── assets/                       # Static Assets
│   │       ├── images/
│   │       └── icons/
│   │
│   ├── package.json
│   ├── .env                              # Environment variables
│   ├── .env.development
│   ├── .env.production
│   └── Dockerfile                        # Frontend containerization
│
├── database/                             # Database Scripts
│   ├── schema.sql                        # Database schema
│   ├── seed.sql                          # Sample data
│   └── migrations/                       # SQL migration scripts
│
├── docs/                                 # Documentation
│   ├── api/                              # API Documentation
│   │   └── api-reference.md
│   ├── srs/                              # SRS Document
│   │   └── SRS.md
│   └── deployment/                       # Deployment Guides
│       ├── docker-setup.md
│       └── production-deploy.md
│
├── docker-compose.yml                    # Multi-container setup
├── README.md                             # Project overview
├── .gitignore
└── LICENSE
```

---

## API Endpoints Summary

| Module | Endpoint | Method | Description |
|--------|----------|--------|-------------|
| Auth | /api/auth/login | POST | User login |
| Auth | /api/auth/register | POST | User registration |
| Auth | /api/auth/refresh | POST | Refresh JWT token |
| Users | /api/users | GET | Get all users |
| Users | /api/users/:id | GET/PUT/DELETE | User operations |
| Products | /api/products | GET/POST | List/Create products |
| Products | /api/products/:id | GET/PUT/DELETE | Product operations |
| Inventory | /api/inventory/stock | GET | Get stock levels |
| Inventory | /api/inventory/adjust | POST | Adjust stock |
| Inventory | /api/inventory/movements | GET | Stock movement history |
| Inquiries | /api/inquiries | GET/POST | List/Create inquiries |
| Inquiries | /api/inquiries/:id | GET/PUT/DELETE | Inquiry operations |
| Quotations | /api/quotations | GET/POST | List/Create quotations |
| Quotations | /api/quotations/:id | GET/PUT | Quotation operations |
| Quotations | /api/quotations/:id/convert | POST | Convert to order |
| Orders | /api/orders | GET/POST | List/Create orders |
| Orders | /api/orders/:id | GET/PUT | Order operations |
| Orders | /api/orders/:id/complete | POST | Complete order |
| Reports | /api/reports/inventory | GET | Inventory value report |
| Reports | /api/reports/low-stock | GET | Low stock report |
| Reports | /api/reports/movements | GET | Stock movement report |
| Reports | /api/reports/export | GET | Export reports (CSV/PDF) |

---

## Database Schema

```sql
-- Users table
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'STAFF') DEFAULT 'STAFF',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Products table
CREATE TABLE products (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(200) NOT NULL,
    sku VARCHAR(50) UNIQUE NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    quantity INT DEFAULT 0,
    category VARCHAR(100),
    min_stock_level INT DEFAULT 10,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Inquiries table
CREATE TABLE inquiries (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(200) NOT NULL,
    customer_email VARCHAR(100),
    customer_phone VARCHAR(20),
    message TEXT NOT NULL,
    status ENUM('OPEN', 'IN_PROGRESS', 'CLOSED') DEFAULT 'OPEN',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Quotations table
CREATE TABLE quotations (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    quotation_number VARCHAR(50) UNIQUE NOT NULL,
    customer_name VARCHAR(200) NOT NULL,
    customer_email VARCHAR(100),
    customer_phone VARCHAR(20),
    subtotal DECIMAL(10, 2) DEFAULT 0,
    tax_rate DECIMAL(5, 2) DEFAULT 0,
    tax_amount DECIMAL(10, 2) DEFAULT 0,
    total DECIMAL(10, 2) DEFAULT 0,
    status ENUM('DRAFT', 'SENT', 'APPROVED', 'REJECTED') DEFAULT 'DRAFT',
    notes TEXT,
    valid_until DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Quotation Items table
CREATE TABLE quotation_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    quotation_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10, 2) NOT NULL,
    total_price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (quotation_id) REFERENCES quotations(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id)
);

-- Orders table
CREATE TABLE orders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_number VARCHAR(50) UNIQUE NOT NULL,
    quotation_id BIGINT,
    customer_name VARCHAR(200) NOT NULL,
    customer_email VARCHAR(100),
    customer_phone VARCHAR(20),
    subtotal DECIMAL(10, 2) DEFAULT 0,
    tax_rate DECIMAL(5, 2) DEFAULT 0,
    tax_amount DECIMAL(10, 2) DEFAULT 0,
    total DECIMAL(10, 2) DEFAULT 0,
    status ENUM('PENDING', 'PROCESSING', 'COMPLETED', 'CANCELLED') DEFAULT 'PENDING',
    notes TEXT,
    shipped_date DATE,
    completed_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (quotation_id) REFERENCES quotations(id)
);

-- Order Items table
CREATE TABLE order_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10, 2) NOT NULL,
    total_price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id)
);

-- Stock Movements table
CREATE TABLE stock_movements (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    product_id BIGINT NOT NULL,
    movement_type ENUM('IN', 'OUT') NOT NULL,
    quantity INT NOT NULL,
    previous_quantity INT NOT NULL,
    new_quantity INT NOT NULL,
    reference_type VARCHAR(50), -- ORDER, ADJUSTMENT, RETURN
    reference_id BIGINT,
    notes TEXT,
    created_by BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products(id),
    FOREIGN KEY (created_by) REFERENCES users(id)
);
```

---

## Technology Stack

### Backend
- Java 17+
- Spring Boot 3.x
- Spring Security (JWT)
- Spring Data JPA
- PostgreSQL/MySQL
- Maven
- Lombok
- MapStruct (DTO mapping)
- iText/OpenPDF (PDF export)
- Apache Commons CSV

### Frontend
- React 18+
- React Router v6
- Axios
- Context API for state management
- CSS Modules / Styled Components
- React Hook Form (form handling)
- Yup (validation)

### DevOps
- Docker & Docker Compose
- GitHub Actions (CI/CD)

---

## Development Phases

**Phase 1: Foundation**
- Set up project structure
- Database schema design
- Authentication & User Management

**Phase 2: Core Modules**
- Product Management
- Inventory Management
- Stock Movement Tracking

**Phase 3: Business Logic**
- Inquiry Management
- Quotation Management
- Order Management

**Phase 4: Reporting & Polish**
- Report Generation
- Export Functionality
- UI Polish & Testing

**Phase 5: Deployment**
- Docker Configuration
- CI/CD Pipeline
- Production Deployment

---

## Key Design Decisions

1. **JWT Authentication**: Stateless authentication for scalability
2. **Role-Based Access**: ADMIN and STAFF roles for access control
3. **DTO Pattern**: Separate DTOs for request/response to decouple from entities
4. **Service Layer**: Business logic isolated in service classes
5. **Stock Movement Log**: Audit trail for all inventory changes
6. **Quotation to Order**: Seamless conversion workflow
7. **Automatic Inventory Update**: Stock reduced on order completion

---

*This structure ensures maintainability, scalability, and clear separation of concerns for the Inventory Management System.*
