# Expense Tracker

Веб апликација за евиденција на лични трошоци по категории и месеци.

- **frontend** – React + Vite
- **backend** – Spring Boot 3 (Java 17), REST API
- **database** – PostgreSQL

## Стартување локално

Потребно е: Java 17+, Maven, Node.js 20+ и PostgreSQL.

```bash
createdb expenses

cd backend
mvn spring-boot:run          # http://localhost:8080

cd frontend
npm install
npm run dev                  # http://localhost:3000
```

Шемата на базата се креира автоматски со Flyway (`backend/src/main/resources/db/migration`).

Build:
```bash
cd backend && mvn package    # target/expense-tracker.jar
cd frontend && npm run build # dist/
```

## Конфигурација (backend)

| Променлива     | Default     |
|----------------|-------------|
| `PORT`         | `8080`      |
| `DB_HOST`      | `localhost` |
| `DB_PORT`      | `5432`      |
| `DB_NAME`      | `expenses`  |
| `DB_USER`      | `postgres`  |
| `DB_PASSWORD`  | `postgres`  |
| `CORS_ORIGINS` | `*`         |

Frontend-от ги праќа барањата на `/api`. Во dev режим Vite ги препраќа на `localhost:8080`.

## API

| Метод  | Патека                                 |
|--------|----------------------------------------|
| GET    | `/api/categories`                      |
| POST   | `/api/categories`                      |
| GET    | `/api/expenses?month=YYYY-MM`          |
| GET    | `/api/expenses/summary?month=YYYY-MM`  |
| POST   | `/api/expenses`                        |
| PUT    | `/api/expenses/{id}`                   |
| DELETE | `/api/expenses/{id}`                   |

Пример тело за POST/PUT:
```json
{ "title": "Ручек", "amount": 350, "categoryId": 1, "spentOn": "2026-12-20" }
```
