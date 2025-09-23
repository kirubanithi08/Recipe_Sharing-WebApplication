Recipe Sharing Spring Boot App (REST + JWT)
--------------------------------------------

What you get:
- Spring Boot application (Maven)
- H2 in-memory DB (no external setup)
- User registration and login with JWT
- CRUD for recipes (secured)
- Comment endpoint (secured)
- Security: Spring Security + custom JWT filter

Run:
1. mvn spring-boot:run
2. H2 console: http://localhost:8080/h2-console (jdbc url already set)
3. Register: POST /api/auth/register  -> { "username": "user", "password": "pass" }
4. Login: POST /api/auth/login -> returns { "token": "..." }
   Use header: Authorization: Bearer <token> for protected endpoints
5. CRUD Recipes: /api/recipes

Notes:
- The project is intentionally minimal and beginner-friendly while covering JWT security.
- Change the jwt secret in application.properties for production.

