# UML Диаграммы - Краткая сводка

## 🎯 Быстрый доступ

| Диаграмма | Файл | Описание |
|-----------|------|----------|
| **Компонентов** | [`component-diagram.puml`](component-diagram.puml) | Архитектура системы: Frontend, Backend, Database |
| **Пакетов** | [`package-diagram.puml`](package-diagram.puml) | Организация пакетов и зависимости |
| **Классов** | [`class-diagram.puml`](class-diagram.puml) | Детальная структура классов и их связи |
| **Последовательности (CRUD)** | [`sequence-diagram.puml`](sequence-diagram.puml) | Создание организации |
| **Последовательности (Operations)** | [`special-operations-sequence.puml`](special-operations-sequence.puml) | 5 специальных операций |

## 📊 Визуальная иерархия диаграмм

```
┌─────────────────────────────────────────┐
│   Component Diagram                     │  ← Самый высокий уровень
│   (Архитектура системы)                 │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│   Package Diagram                       │  ← Организация кода
│   (Структура пакетов)                   │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│   Class Diagram                         │  ← Детали реализации
│   (Классы и связи)                      │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│   Sequence Diagrams                     │  ← Поведение системы
│   (Взаимодействие компонентов)         │
└─────────────────────────────────────────┘
```

## 🔍 Когда использовать какую диаграмму

### 1. Component Diagram
**Используйте для:**
- Понимания общей архитектуры
- Объяснения взаимодействия Frontend ↔ Backend ↔ Database
- Презентаций проекта
- Документации развертывания

**Аудитория:** Архитекторы, DevOps, менеджеры

### 2. Package Diagram
**Используйте для:**
- Понимания организации кода
- Анализа зависимостей между модулями
- Рефакторинга
- Code review

**Аудитория:** Разработчики, архитекторы

### 3. Class Diagram
**Используйте для:**
- Изучения структуры данных
- Понимания бизнес-логики
- Разработки новых фич
- Анализа моделей

**Аудитория:** Разработчики, аналитики

### 4. Sequence Diagrams
**Используйте для:**
- Понимания потока выполнения
- Отладки проблем
- Оптимизации производительности
- Документации API

**Аудитория:** Разработчики, QA

## 📈 Ключевые метрики проекта

| Метрика | Значение |
|---------|----------|
| **Layers** | 3 (Frontend, Backend, Database) |
| **Packages** | 10 |
| **Entities** | 4 (Organization, Coordinates, Address, Location) |
| **DTOs** | 5 |
| **Repositories** | 4 |
| **REST Resources** | 4 |
| **REST Endpoints** | 20+ |
| **Special Operations** | 5 |
| **Technologies** | Java 17, Jakarta EE 10, Angular 18, PostgreSQL 16 |

## 🏗️ Архитектурные паттерны (сводка)

### Backend
- ✅ **Layered Architecture** (Слоистая архитектура)
- ✅ **Repository Pattern** (Паттерн репозитория)
- ✅ **DTO Pattern** (Объекты передачи данных)
- ✅ **Mapper Pattern** (MapStruct)
- ✅ **REST API** (JAX-RS)

### Frontend
- ✅ **Component-based** (Angular компоненты)
- ✅ **Service Pattern** (Сервисы для бизнес-логики)
- ✅ **Reactive Programming** (RxJS Observables)
- ✅ **Routing** (Angular Router)

### Communication
- ✅ **REST** (HTTP/JSON)
- ✅ **WebSocket** (Real-time updates)

## 🎨 Цветовая кодировка диаграмм

| Цвет | Назначение |
|------|------------|
| 🔵 **Голубой** | Entities / Models |
| 🟡 **Желтый** | DTOs / JSON |
| 🟢 **Зеленый** | Repositories / Data Access |
| ⚪ **Серый** | Resources / Controllers |
| 🔴 **Розовый** | Mappers / Enums |
| 🟠 **Оранжевый** | Database / External |

## 🚀 Быстрый старт

### Просмотр онлайн
1. Откройте http://www.plantuml.com/plantuml/uml/
2. Скопируйте содержимое любого `.puml` файла
3. Вставьте в редактор и просмотрите

### Локальный просмотр (VS Code)
```bash
# 1. Установите расширение
code --install-extension jebbs.plantuml

# 2. Откройте файл
code component-diagram.puml

# 3. Нажмите Alt+D для предпросмотра
```

### Генерация изображений
```bash
# Установка PlantUML
brew install plantuml  # macOS
choco install plantuml # Windows
apt install plantuml   # Linux

# Генерация всех диаграмм
cd docs
plantuml *.puml

# Будут созданы PNG файлы
```

## 📚 Дополнительная документация

- [Полная документация диаграмм](README.md)
- [Технический README](../README.md)
- [Инструкции по запуску](../QUICK_START.md)
- [Инструкции по деплою](../DEPLOYMENT.md)

## 🔗 Полезные ссылки

- **PlantUML**: https://plantuml.com/
- **PlantUML Guide**: https://plantuml.com/guide
- **Online Editor**: http://www.plantuml.com/plantuml/uml/
- **VS Code Extension**: https://marketplace.visualstudio.com/items?itemName=jebbs.plantuml

## 💡 Подсказки

- **Для презентации**: Используйте Component Diagram
- **Для разработки**: Используйте Class Diagram + Sequence Diagrams
- **Для онбординга**: Начните с Package Diagram, затем Class Diagram
- **Для отладки**: Используйте Sequence Diagrams

## 📝 Обновление диаграмм

Диаграммы необходимо обновлять при:
- ✅ Добавлении новых сущностей
- ✅ Изменении структуры классов
- ✅ Добавлении новых REST endpoints
- ✅ Изменении архитектуры
- ✅ Рефакторинге пакетов

---

**Последнее обновление**: Декабрь 2025  
**Версия диаграмм**: 1.0  
**Формат**: PlantUML (.puml)

