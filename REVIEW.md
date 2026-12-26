# Homeexa — code review and maintenance guide

## Architecture
Browser → Thymeleaf template → MVC controller → Spring Data repository → MySQL. Spring Security handles authentication and role checks. CurrentUserService resolves the authenticated account. The existing package structure and database entities are retained.

## File-by-file inventory (original 44 files)

| File | Responsibility / review |
|---|---|
| pom.xml | Maven dependencies; parent reordered and XML formatted. |
| .gitignore | Existing ignore rules retained. |
| README.md | Setup and limitations; admin bootstrap instructions updated. |
| application.properties | MySQL and server configuration; environment overrides for credentials. |
| HomeexaApplication.java | Spring Boot entry point. |
| AdminController.java | Dashboard totals and listing activation; admin-only routes. |
| AuthController.java | Registration and BCrypt; force enabled and restrict role. |
| BookingController.java | Booking creation; reject past times, inactive listings and blank address/PIN. |
| CustomerController.java | Profile, booking history and review; duplicate review check. |
| HomeController.java | Public browsing, filters and role redirect; null-safe search and active-only details. |
| ProviderController.java | Service publishing and booking updates; price and transition checks. |
| DataInitializer.java | Seeds 12 categories; admin creation requires environment password. |
| SecurityConfig.java | Role access rules, login, BCrypt and CSRF defaults. |
| CurrentUserService.java | Looks up authenticated user. |
| AppUser.java | Account fields; required email and password validation. |
| Booking.java | Customer, provider, schedule, amount and status. |
| BookingStatus.java | Booking state enumeration. |
| HomeService.java | Listing, price, provider, category and PIN coverage. |
| PaymentMethod.java | Online or cash selection. |
| PaymentStatus.java | Payment lifecycle values; no gateway. |
| Review.java | Rating and comment associated with a booking. |
| Role.java | Customer, provider, admin roles. |
| ServiceCategory.java | Category metadata and presentation-only stock image URL. |
| BookingRepository.java | Customer/provider booking queries and status counts. |
| CategoryRepository.java | Category persistence. |
| ReviewRepository.java | Service reviews and duplicate booking lookup. |
| ServiceRepository.java | Active and provider listing queries. |
| UserRepository.java | Email lookup and role counts. |
| access-denied.html | Unauthorized access page. |
| admin-dashboard.html | Administrative tables and service toggles. |
| booking-form.html | Schedule, address, payment selection; date helper loaded. |
| customer-dashboard.html | Booking history and review links. |
| fragments.html | Shared navigation/footer; role-aware links and logout. |
| index.html | Landing page, hero and category photos. |
| login.html | Login form and feedback. |
| profile.html | Customer profile form. |
| provider-dashboard.html | Provider listings and booking actions; context-specific transitions and photos. |
| provider-service-form.html | Publish service form. |
| register.html | Registration; validation messages and password not echoed. |
| review.html | Rating submission form. |
| service-detail.html | Listing details and category photo. |
| services.html | Search, selected category and listing photos. |
| style.css | Responsive styles, formatted and photo layouts added. |
| app.js | Local-date minimum for booking input. |

## Remaining limitations
- Stock photo URLs are remote Unsplash references, not bundled photos. Network access prevented checking their content or availability. Some categories share generic imagery. A local SVG fallback is provided; verify or replace all stock images before publishing.
- No Maven executable or running MySQL was available in the editing environment. Build, template rendering and integration flows have not been executed.
- Online payments are placeholders. No actual gateway, provider verification, notifications or double-booking protection. Duplicate-review precheck is not a substitute for transactional handling of concurrent submissions.
- Controllers still contain business logic. A future refactor can introduce DTOs, service-layer transactions, exception handling and integration tests. Profile validation, registration field allowlisting and production database migrations need further hardening.

## Manual verification in STS
1. Import Existing Maven Projects and select the folder containing pom.xml. Set Java 21 and configure MySQL credentials.
2. Set HOMEEXA_ADMIN_PASSWORD in Run Configurations > Environment for a fresh admin account.
3. Run Maven clean test, then launch HomeexaApplication as Spring Boot App.
4. Register customer and provider accounts. Publish a listing and check image loading and category filtering.
5. Book a future slot; check rejection of past times and inactive services. Accept, complete and review. Check that invalid transitions and duplicate reviews are blocked.
6. Check role-specific navigation, sign out, and admin service activation. Verify mobile layout and image fallback with network disabled.
