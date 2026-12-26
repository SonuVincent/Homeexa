# Homeexa – Your Trusted Home Service Partner

Homeexa is a Spring Boot + Thymeleaf + MySQL web application that connects customers with local home-service professionals. It supports customer accounts, provider service listings, PIN-code-based service discovery, appointment requests, booking status management, cash-on-delivery/online-payment workflow status, reviews and an admin dashboard.

## 1. Technology stack
- Java 21
- Spring Boot 3.3.5 (Spring MVC)
- Thymeleaf, HTML5, CSS3 and vanilla JavaScript
- Spring Security with BCrypt password hashing
- Spring Data JPA / Hibernate
- MySQL-compatible database (XAMPP MariaDB or MySQL)
- Maven

## 2. Modules
### Customer
- Register and sign in; update profile, phone and address.
- Search services by keyword, category and ZIP/PIN code.
- Book a service for a date and time with address and notes.
- View booking status and payment status.
- Review a completed booking (1–5 stars plus comments).

### Service provider
- Register with the Provider account type.
- Publish a service with category, description, base price and comma-separated service PIN codes.
- View booking requests and accept, reject or mark accepted bookings completed.

### Administrator
- Seeded administrator account.
- Dashboard totals for customers, providers, services, bookings and pending bookings.
- View users, service listings and bookings; activate/deactivate service listings.

### Service categories
Electrical, Plumbing, Cleaning, AC and Appliances, Carpentry, Painting, Pest Control, Home Interior and Decoration, Home Security, Gardening and Outdoor, Home Assistance, Moving and Relocation.

## 3. Project structure
```text
homeexa/
├── pom.xml
├── README.md
└── src/main/
    ├── java/com/homeexa/
    │   ├── HomeexaApplication.java
    │   ├── config/       # SecurityConfig, DataInitializer
    │   ├── controller/   # Home, Auth, Customer, Provider, Booking, Admin
    │   ├── model/        # JPA entities and enums
    │   ├── repository/   # Spring Data repositories
    │   └── service/      # Current user helper
    └── resources/
        ├── application.properties
        ├── templates/    # Thymeleaf pages
        └── static/css, js
```

## 4. Run locally
1. Install JDK 21.0.10, Maven (or STS) and XAMPP. Start MySQL in XAMPP. See XAMPP_SETUP.md.
2. Create a database (optional because the JDBC URL includes `createDatabaseIfNotExist=true`):
   ```sql
   CREATE DATABASE homeexa_db;
   ```
3. Open `src/main/resources/application.properties` and set your MySQL username/password.
4. Run from the project root:
   ```bash
   mvn clean spring-boot:run
   ```
5. Open http://localhost:8080.

Hibernate creates/updates the tables using `spring.jpa.hibernate.ddl-auto=update`. For production, replace this with Flyway/Liquibase migrations and `validate`.

## 5. Initial administrator
Set the environment variable `HOMEEXA_ADMIN_PASSWORD` before the first launch to create `admin@homeexa.com`. Use a strong unique password. If unset, no new admin is created. Existing database accounts are unchanged; rotate any old demo password manually.

## 6. Typical demonstration flow
1. Register a customer at `/register`.
2. Register a second account using account type **Service provider**.
3. Sign in as the provider, open Provider dashboard and publish a service. Enter the service PIN codes separated by commas (for example `506001, 506002`).
4. Sign in as customer, search services by PIN code, open a listing and book a future date/time.
5. Sign in as provider and accept/reject the request; mark an accepted booking completed after the job.
6. Sign in as customer and submit a rating/review for the completed booking.
7. Sign in as admin to inspect users, listings and bookings.

## 7. Payment and notification implementation notes
- **Cash on delivery:** booking records the selected method and starts as unpaid.
- **Online:** this starter records `ONLINE` with `PENDING` payment status. It does not collect money yet. To accept real payments, integrate a provider such as Razorpay or Stripe on the server side, create an order, verify the gateway signature/webhook, and only then set `PAID`. Never trust a payment-success value sent by browser JavaScript.
- **Notifications:** booking state changes are persisted and visible on the dashboards. Email/SMS/WhatsApp delivery is not wired in this starter. Add an email provider (SMTP) or SMS provider and trigger messages after successful database transactions.

## 8. Important production hardening
This is a learning/portfolio MVP, not a production-certified marketplace. Before real customers use it:
- Add CSRF-protected forms (Spring Security enables CSRF by default; do not disable it).
- Add authorization checks for every record and state transition, cancellation rules, provider verification and admin moderation.
- Add server-side validation for dates, price ranges, ZIP codes and booking conflicts; prevent double-booking with transactional slot locking.
- Add a proper service-area table instead of comma-separated PIN codes.
- Add payment gateway order creation, webhook signature verification and refunds.
- Add notification preferences, email/SMS templates and retry handling.
- Add pagination, audit logs, rate limiting, image upload validation and privacy/data-retention controls.
- Add integration tests and database migrations; use environment variables/secrets manager in deployment.

## 9. Notes about the current MVP
- Provider registration is open for demonstration; production should require provider approval and identity/business verification.
- Service availability is checked against the provider's comma-separated PIN-code list. Blank list means the service listing is treated as available in all locations.
- Online payment is a workflow placeholder only; no card/UPI details are collected or stored.
- Notifications are dashboard-visible status updates; outbound delivery is a future integration.
- No external map/geocoding API is required; customers enter their service address and PIN code manually.
