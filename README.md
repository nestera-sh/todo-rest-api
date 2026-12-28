# CRUD Checklist

REST API для управления списком задач, написанный на **Spring Boot + PostgreSQL**.

## Стек технологий

- Java 21
- Spring Boot 4.1.0 (Spring Web MVC, Spring Data JPA, Hibernate)
- PostgreSQL 16
- Maven
- Docker / Docker Compose

## Запуск через Docker (рекомендуется)

Требуется установленный Docker с плагином Docker Compose.

1. Скопировать шаблон переменных окружения:

   ```bash
   cp .env.example .env
   ```

2. При необходимости отредактировать `.env` (имя БД, пользователь, пароль).

3. Собрать и запустить приложение вместе с базой данных:

   ```bash
   docker compose up --build
   ```

После запуска приложение доступно по адресу:

`http://localhost:8080/api/tasks`

**Остановка контейнеров (данные БД сохранятся):**

```bash
docker compose down
```

**Остановка контейнеров с удалением данных БД:**

```bash
docker compose down -v
```

## Запуск без Docker

1. Установить PostgreSQL и создать базу данных `checklistdatabase`.

2. Создать таблицу `tasks`:

   ```sql
   CREATE TABLE tasks (
       id      BIGSERIAL PRIMARY KEY,
       title   VARCHAR(255),
       comment VARCHAR(255),
       done    BOOLEAN DEFAULT FALSE
   );
   ```

3. В файле `proto/src/main/resources/application.properties` указать данные подключения к БД (или задать переменные окружения `DB_URL`, `DB_USER`, `DB_PASSWORD`):

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/checklistdatabase
   spring.datasource.username=your_user
   spring.datasource.password=your_password
   ```

4. Собрать и запустить приложение:

   ```bash
   cd proto
   ./mvnw spring-boot:run
   ```

## API

Базовый путь: `/api/tasks`

| Метод | Endpoint | Описание |
|---|---|---|
| `GET` | `/api/tasks` | Получить все задачи (невыполненные сверху) |
| `GET` | `/api/tasks/{id}` | Получить задачу по ID |
| `POST` | `/api/tasks` | Создать задачу |
| `PUT` | `/api/tasks/{id}` | Обновить задачу |
| `PATCH` | `/api/tasks/{id}/toggle` | Переключить статус `done` |
| `DELETE` | `/api/tasks/{id}` | Удалить задачу |
| `DELETE` | `/api/tasks` | Удалить все задачи |

## Примеры запросов

**Создать задачу:**

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Купить молоко","comment":"2 литра","done":false}'
```

**Получить все задачи:**

```bash
curl http://localhost:8080/api/tasks
```

**Получить задачу по ID:**

```bash
curl http://localhost:8080/api/tasks/1
```

**Переключить статус задачи:**

```bash
curl -X PATCH http://localhost:8080/api/tasks/1/toggle
```

**Удалить задачу:**

```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

## Переменные окружения

| Переменная | Описание | Значение по умолчанию |
|---|---|---|
| `DB_NAME` | Имя базы данных | `checklistdatabase` |
| `DB_USER` | Пользователь PostgreSQL | `postgres` |
| `DB_PASSWORD` | Пароль PostgreSQL | `postgres` |
| `DB_URL` | JDBC URL (для Docker) | `jdbc:postgresql://db:5432/checklistdatabase` |
| `DDL_AUTO` | Режим Hibernate `ddl-auto` | `update` |
| `SERVER_PORT` | Порт приложения | `8080` |

