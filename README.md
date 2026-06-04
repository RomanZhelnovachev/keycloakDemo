# Spring Boot + Keycloak integration

## Описание

Приложение демонстрирует интеграцию Spring Boot с Keycloak через Spring Security OAuth2 Resource Server.

Реализовано:
- 3 защищённых REST эндпоинта (admin, user, moderator)
- регистрация пользователей через Keycloak Admin API
- назначение ролей пользователям
- проверка доступа по ролям через JWT

---

## Технологии

- Java 17
- Spring Boot
- Spring Security
- OAuth2 Resource Server
- Keycloak 21.1.0
- Docker / Docker Compose

---

## Запуск проекта

### 1. Запуск контейнеров

```bash
docker compose up --build
```

### 2. Доступ к сервисам

**Keycloak:**  
http://localhost:8080

**Spring Boot:**  
http://localhost:8081

---

## Настройка Keycloak

## Автоматическая настройка Keycloak (realm import)

Проект поддерживает автоматическое создание realm и ролей через импорт конфигурации Keycloak.

При запуске через Docker Compose используется файл:


keycloak/realm-export.json


Он автоматически подгружается при старте контейнера Keycloak и содержит:

- realm: `my_realm`
- роли: `ADMIN`, `USER`, `MODERATOR`
- базовую конфигурацию для работы приложения

### Как это работает

При запуске:

```bash
docker compose up --build

Keycloak автоматически:

импортирует realm из realm-export.json
создаёт все необходимые роли
применяет конфигурацию без ручной настройки через UI
Преимущество

Это позволяет развернуть проект полностью с нуля одной командой без ручного создания:

realm
ролей
базовой конфигурации

## Регистрация пользователей

### Endpoint

```
POST http://localhost:8081/api/register
```

### Body

```json
{
  "username": "user",
  "password": "1234",
  "email": "user@mail.com",
  "role": "USER"
}
```

### Описание

Создаёт пользователя в Keycloak, устанавливает пароль и назначает роль.

---

## Получение токена

### Request

```
POST http://localhost:8080/realms/my_realm/protocol/openid-connect/token
```

**Body (x-www-form-urlencoded):**
```
client_id=admin-cli
grant_type=password
username=user
password=1234
```

### Ответ

`access_token` используется для авторизации запросов

---

## API эндпоинты

Все запросы требуют заголовок:

```
Authorization: Bearer <token>
```

### USER endpoint

```
GET /api/user
```

### MODERATOR endpoint

```
GET /api/moder
```

### ADMIN endpoint

```
GET /api/admin
```

---

## Права доступа

| Endpoint | Required Role |
|----------|--------------|
| `/api/user` | USER |
| `/api/moder` | MODERATOR |
| `/api/admin` | ADMIN |

---

## Работа авторизации

JWT проверяется через issuer:

```
http://keycloak:8080/realms/my_realm
```

Роли берутся из claim:

```
realm_access.roles
```

Роли преобразуются в Spring Security authorities с префиксом `ROLE_`

---

## Docker архитектура

Keycloak и Spring Boot запускаются в отдельных контейнерах.

Spring Boot зависит от готовности Keycloak (healthcheck в docker-compose).

---

## Проверка работы

1. Получить token через Keycloak
2. Подставить token в Authorization header
3. Вызвать нужный endpoint
4. Проверить 200 или 403 в зависимости от роли

---

## Примечание

Роли должны быть realm roles в Keycloak.