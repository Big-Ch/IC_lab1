# Система управления организациями

Информационная система для управления объектами класса Organization на базе Jakarta EE.

## Описание

Система предоставляет следующие возможности:
- CRUD операции над организациями
- Пагинация, фильтрация и сортировка
- Real-time синхронизация изменений через WebSocket
- Специальные операции (удаление по типу, расчет суммы рейтингов, поиск по префиксу и др.)
- Аутентификация и авторизация пользователей
- Админ-панель для управления пользователями

## Технологии

### Backend
- Jakarta EE 9.1
- EclipseLink (JPA)
- PostgreSQL
- WebSocket
- JAX-RS
- CDI Beans
- MapStruct
- Lombok

### Frontend
- Angular 18+
- TypeScript
- PrimeNG
- RxJS

## Структура проекта

```
├── src/main/java/org/lab/
│   ├── model/              # Entity классы
│   │   ├── Organization.java
│   │   ├── Address.java
│   │   ├── Coordinates.java
│   │   ├── Location.java
│   │   └── enums/
│   ├── repository/         # Репозитории для работы с БД
│   ├── resource/           # REST API endpoints
│   ├── json/               # DTO классы
│   ├── mapper/             # MapStruct мапперы
│   ├── security/           # Аутентификация и авторизация
│   ├── websocket/          # WebSocket endpoints
│   └── util/               # Утилиты
├── src/main/resources/
│   └── META-INF/
│       ├── persistence.xml # Конфигурация JPA
│       └── beans.xml       # Конфигурация CDI
├── frontend/               # Angular приложение
│   └── src/app/
│       ├── component/      # Компоненты
│       ├── service/        # Сервисы
│       ├── guard/          # Guards для роутинга
│       └── json.ts         # TypeScript интерфейсы
└── build.gradle           # Конфигурация сборки
```

## Модель данных

### Organization
- `id` (int) - уникальный идентификатор
- `name` (String) - название организации
- `coordinates` (Coordinates) - координаты
- `creationDate` (LocalDate) - дата создания
- `officialAddress` (Address) - официальный адрес
- `annualTurnover` (long) - годовой оборот
- `employeesCount` (Integer) - количество сотрудников
- `rating` (Double) - рейтинг
- `type` (OrganizationType) - тип организации
- `postalAddress` (Address) - почтовый адрес

### Coordinates
- `x` (Float) - координата X
- `y` (int) - координата Y

### Address
- `street` (String) - улица (макс. 180 символов)

### OrganizationType (enum)
- `GOVERNMENT` - государственная
- `PRIVATE_LIMITED_COMPANY` - общество с ограниченной ответственностью
- `OPEN_JOINT_STOCK_COMPANY` - открытое акционерное общество

## REST API

### Organizations

- `GET /api/organizations` - получить список организаций (с пагинацией, фильтрацией, сортировкой)
- `GET /api/organizations/{id}` - получить организацию по ID
- `POST /api/organizations` - создать организацию
- `PATCH /api/organizations` - обновить организацию
- `DELETE /api/organizations/{id}` - удалить организацию
- `GET /api/organizations/types` - получить список типов организаций

### Special Operations

- `DELETE /api/organizations/operations/delete-by-type/{type}` - удалить одну организацию по типу
- `GET /api/organizations/operations/sum-ratings` - сумма всех рейтингов
- `GET /api/organizations/operations/name-starts-with/{prefix}` - поиск по префиксу имени
- `GET /api/organizations/operations/average-employees-top10` - средние сотрудники топ-10
- `PATCH /api/organizations/operations/change-address-top2` - изменить адрес топ-2

### Authentication

- `POST /api/auth/login` - вход
- `POST /api/auth/register` - регистрация

### WebSocket

- `ws://localhost:8080/lab1/ws/organizations` - real-time обновления

## Быстрый старт

### 1. Установите зависимости

```bash
# Backend - требуется только Gradle (обёртка gradle wrapper уже включена)
./gradlew build

# Frontend
cd frontend
npm install
```

### 2. Настройте базу данных

Создайте PostgreSQL базу данных и настройте подключение в вашем сервере приложений (см. DEPLOYMENT.md).

### 3. Соберите проект

```bash
# Собрать frontend
cd frontend
npm run build
cd ..

# Собрать WAR
./gradlew clean build
```

### 4. Разверните на сервере

См. подробные инструкции в [DEPLOYMENT.md](DEPLOYMENT.md).

## Разработка

### Backend

Для разработки backend используйте IDE с поддержкой Jakarta EE (IntelliJ IDEA Ultimate, Eclipse IDE).

1. Импортируйте проект как Gradle проект
2. Настройте сервер приложений в IDE
3. Запустите сервер с hot-reload

### Frontend

```bash
cd frontend

# Режим разработки с hot-reload
npm start

# Приложение будет доступно на http://localhost:4200
# API запросы проксируются на backend (настроено в proxy.conf.json)
```

### Сборка только frontend

```bash
cd frontend
npm run build
# Результат в frontend/dist/frontend/browser/
```

### Сборка только backend

```bash
./gradlew war
# Результат в build/libs/lab1.war
```

## Тестирование

### Backend

```bash
./gradlew test
```

### Frontend

```bash
cd frontend
npm test
```

## Особенности реализации

1. **Валидация**: Реализована на трех уровнях:
   - Frontend (Angular forms)
   - Backend (Jakarta Validation)
   - Database (constraints)

2. **Real-time обновления**: WebSocket автоматически обновляет интерфейс всех подключенных клиентов

3. **Каскадное удаление**: При удалении организации автоматически удаляются связанные адреса

4. **Пагинация**: Реализована на уровне БД для оптимальной производительности

5. **Фильтрация**: Поддерживает полнотекстовый поиск с неполным совпадением

## Лицензия

MIT

## Контакты

Для вопросов обращайтесь к преподавателю курса "Информационные системы".

