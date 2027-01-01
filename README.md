# Student CRUD: Spring Boot + Vue

A small learning project that adds, lists, edits and deletes students.

```
Browser (Vue)  ->  Spring Boot REST API  ->  PostgreSQL
```
# Supabase Connection
```
spring.application.name=demo

spring.datasource.url=jdbc:postgresql://aws-1-ap-southeast-2.pooler.supabase.com:5432/postgres?sslmode=require
spring.datasource.username=postgres.wxvejbfaxsenufndgsqq
spring.datasource.password=${DB_PASSWORD}

spring.datasource.hikari.maximum-pool-size=5
spring.datasource.hikari.minimum-idle=1

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Tech stack

- Backend: Java 21, Spring Boot 4, Spring Data JPA, Validation, Lombok
- Frontend: Vue 3, TypeScript, Vite
- Database: PostgreSQL (Supabase or local)

## Folder structure

```
demo/                                 Backend
  pom.xml                             Java libraries
  src/main/java/com/example/demo/
    DemoApplication.java              Starting point
    student/
      Student.java                    Database table
      StudentRepository.java          Database operations
      StudentController.java          REST API
  src/main/resources/
    application.properties            Settings
frontend/                             Frontend
  vite.config.ts                      Forwards /api to port 8080
  src/
    main.ts                           Starts Vue
    App.vue                           Form and table
```

## Requirements

- JDK 21
- Node.js 22.18+ or 24.12+
- A PostgreSQL database

## Run

### 1. Backend (Windows Command Prompt)

Replace the values with your own database details.

```bat
cd demo
set "DB_URL=jdbc:postgresql://HOST:5432/postgres?sslmode=require"
set "DB_USERNAME=your_username"
set "DB_PASSWORD=your_password"
mvnw.cmd spring-boot:run
```

On macOS or Linux, use `export NAME='value'` and `./mvnw spring-boot:run`.

For a local database without SSL, remove `?sslmode=require`.

The `students` table is created automatically.

### 2. Frontend (second window)

```bat
cd frontend
npm install
npm run dev
```

Open the address Vite prints, usually http://localhost:5173.

## API

| Method | URL                  | Action |
|--------|----------------------|--------|
| GET    | `/api/students`      | List   |
| POST   | `/api/students`      | Create |
| PUT    | `/api/students/{id}` | Update |
| DELETE | `/api/students/{id}` | Delete |

Example body for POST and PUT:

```json
{ "name": "Rahim", "email": "rahim@example.com", "course": "Java" }
```

## Reusing this code

To make another CRUD feature, such as Book:

1. Copy the `student` package and rename the classes.
2. Change the fields, table name, `update()` method and API path.
3. Update the fields and `API` address in `App.vue`.

## Practice ideas

- Add a `phone` field
- Add search by name
- Move the logic into a `StudentService`
- Show validation messages in the form

## Note

This is for learning. It has no login or access control, so do not deploy it publicly as it is.
