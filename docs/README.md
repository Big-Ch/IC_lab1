# UML Диаграммы - Organization Management System

Этот каталог содержит UML-диаграммы разработанного приложения для управления организациями.

## 📋 Содержание

### 1. **Диаграмма компонентов** (`component-diagram.puml`)
Высокоуровневое представление архитектуры системы, показывающее:
- Frontend слой (Angular)
- Backend слой (WildFly + Jakarta EE)
- Database слой (PostgreSQL)
- Взаимодействие между компонентами
- API интерфейсы (REST и WebSocket)

### 2. **Диаграмма пакетов** (`package-diagram.puml`)
Показывает архитектурную организацию проекта на уровне пакетов и их зависимости.

**Основные пакеты:**
- `model` - доменные сущности (Entity классы)
- `json` - DTO объекты для REST API
- `repository` - слой доступа к данным (Data Access Layer)
- `mapper` - MapStruct мапперы для конвертации Entity ↔ DTO
- `resource` - REST контроллеры (JAX-RS endpoints)
- `util` - вспомогательные классы
- `websocket` - WebSocket для real-time уведомлений
- `filter` - фильтры (CORS)
- `config` - конфигурация

### 3. **Диаграмма классов** (`class-diagram.puml`)
Детальная диаграмма классов, показывающая:
- Доменные модели с их атрибутами и методами
- DTO классы
- Репозитории и их иерархию
- REST ресурсы
- Связи между классами

**Ключевые элементы:**
- `Organization` - основная сущность
- `Coordinates`, `Address`, `Location` - связанные сущности
- `OrganizationRepository` - специальные операции
- `OrganizationResource` - CRUD операции
- `OrganizationOperationsResource` - спецоперации

### 4. **Диаграмма последовательности - Создание организации** (`sequence-diagram.puml`)
Показывает поток выполнения при создании новой организации:
1. Клиент отправляет POST запрос
2. Валидация данных
3. Создание/получение Coordinates
4. Создание/получение Address
5. Сохранение Organization
6. WebSocket уведомление
7. Ответ клиенту

### 5. **Диаграмма последовательности - Специальные операции** (`special-operations-sequence.puml`)
Показывает выполнение 5 специальных операций:
1. **Delete by Type** - удаление по типу организации
2. **Sum Ratings** - сумма всех рейтингов
3. **Find by Name Prefix** - поиск по префиксу имени
4. **Average Employees Top 10** - средний размер сотрудников топ-10
5. **Change Address Top 2** - изменение адреса топ-2

## 🔧 Как использовать

### Просмотр диаграмм

#### Вариант 1: Online-редакторы
1. **PlantUML Online Editor**: http://www.plantuml.com/plantuml/uml/
2. **PlantText**: https://www.planttext.com/
3. Скопируйте содержимое `.puml` файла в редактор

#### Вариант 2: VS Code
1. Установите расширение: `PlantUML` (от jebbs)
2. Установите Graphviz: https://graphviz.org/download/
3. Откройте `.puml` файл
4. Нажмите `Alt+D` для предпросмотра

#### Вариант 3: IntelliJ IDEA
1. Установите плагин: `PlantUML Integration`
2. Откройте `.puml` файл
3. Используйте встроенный просмотр

#### Вариант 4: Командная строка
```bash
# Установите PlantUML
brew install plantuml  # macOS
apt install plantuml   # Ubuntu

# Генерация PNG
plantuml component-diagram.puml
plantuml package-diagram.puml
plantuml class-diagram.puml
plantuml sequence-diagram.puml
plantuml special-operations-sequence.puml
```

### Экспорт диаграмм

Диаграммы можно экспортировать в различные форматы:
- PNG (изображение)
- SVG (векторная графика)
- PDF (документ)
- LaTeX (для научных работ)

## 📐 Архитектурные паттерны

Приложение использует следующие паттерны:

1. **Layered Architecture** (Слоистая архитектура)
   - Presentation Layer: REST Resources
   - Business Layer: Services (в Repositories)
   - Data Access Layer: Repositories
   - Domain Layer: Model entities

2. **Repository Pattern**
   - `AbstractRepository<T>` - базовый репозиторий
   - Специализированные репозитории для каждой сущности

3. **DTO Pattern** (Data Transfer Object)
   - Разделение доменных моделей и объектов передачи
   - Использование MapStruct для автоматической конвертации

4. **REST API**
   - JAX-RS для определения endpoints
   - JSON для сериализации/десериализации

5. **WebSocket**
   - Real-time уведомления об изменениях

## 🗃️ Технологии

- **Backend**: Java 17, Jakarta EE 10, JAX-RS, JPA/Hibernate
- **Mapper**: MapStruct
- **Server**: WildFly
- **Database**: PostgreSQL
- **Frontend**: Angular 18
- **Real-time**: WebSocket

## 📊 Статистика проекта

- **Пакеты**: 10
- **Классы**: ~30
- **Entities**: 4 (Organization, Coordinates, Address, Location)
- **REST Endpoints**: 20+
- **Special Operations**: 5

## 📝 Примечания

- Диаграммы созданы в формате PlantUML для удобного редактирования
- Цветовая схема помогает различать типы компонентов
- Включены комментарии для понимания архитектурных решений
- Диаграммы последовательности показывают взаимодействие с БД

## 🔄 Обновление диаграмм

При изменении структуры проекта необходимо обновить соответствующие `.puml` файлы.

## 📧 Контакты

Для вопросов и предложений по улучшению диаграмм обращайтесь к разработчику проекта.

---

**Дата создания диаграмм**: Декабрь 2025  
**Версия приложения**: 1.0  
**Формат диаграмм**: PlantUML

