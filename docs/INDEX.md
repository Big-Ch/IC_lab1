# 📚 Документация проекта - Индекс

> Organization Management System - Полная документация и UML диаграммы

## 🎯 Быстрая навигация

### 📊 UML Диаграммы

| # | Диаграмма | Файл | Формат |
|---|-----------|------|--------|
| 1 | **Компонентов** | [component-diagram.puml](component-diagram.puml) | PlantUML |
| 2 | **Пакетов** | [package-diagram.puml](package-diagram.puml) | PlantUML |
| 3 | **Классов** | [class-diagram.puml](class-diagram.puml) | PlantUML |
| 4 | **Последовательности (CRUD)** | [sequence-diagram.puml](sequence-diagram.puml) | PlantUML |
| 5 | **Последовательности (Операции)** | [special-operations-sequence.puml](special-operations-sequence.puml) | PlantUML |

### 📖 Документация

| Документ | Описание |
|----------|----------|
| [**DIAGRAMS_SUMMARY.md**](DIAGRAMS_SUMMARY.md) | Краткая сводка по всем диаграммам |
| [**README.md**](README.md) | Подробное описание диаграмм и инструкции |

### 🛠️ Утилиты

| Файл | Платформа | Назначение |
|------|-----------|------------|
| [generate-diagrams.sh](generate-diagrams.sh) | Linux/macOS | Генерация PNG/SVG из PlantUML |
| [generate-diagrams.bat](generate-diagrams.bat) | Windows | Генерация PNG/SVG из PlantUML |

## 📋 Содержание документации

```
docs/
├── INDEX.md                              ← Вы здесь
├── README.md                             ← Основная документация диаграмм
├── DIAGRAMS_SUMMARY.md                   ← Краткая сводка
│
├── component-diagram.puml                ← Архитектура системы
├── package-diagram.puml                  ← Организация пакетов
├── class-diagram.puml                    ← Структура классов
├── sequence-diagram.puml                 ← CRUD операции
├── special-operations-sequence.puml      ← Спец. операции
│
├── generate-diagrams.sh                  ← Скрипт генерации (Unix)
└── generate-diagrams.bat                 ← Скрипт генерации (Windows)
```

## 🚀 Быстрый старт

### 1️⃣ Просмотр диаграмм онлайн
```
1. Откройте: http://www.plantuml.com/plantuml/uml/
2. Скопируйте содержимое .puml файла
3. Вставьте в редактор
4. Просмотрите диаграмму
```

### 2️⃣ Генерация изображений

**Windows:**
```batch
cd docs
generate-diagrams.bat
```

**Linux/macOS:**
```bash
cd docs
chmod +x generate-diagrams.sh
./generate-diagrams.sh
```

### 3️⃣ Просмотр в VS Code
```
1. Установите PlantUML расширение
2. Откройте .puml файл
3. Нажмите Alt+D
```

## 🎨 Типы диаграмм

### Component Diagram (Диаграмма компонентов)
**Уровень:** Система  
**Показывает:** Frontend ↔ Backend ↔ Database  
**Для кого:** Архитекторы, DevOps  
**Когда использовать:** Понимание общей архитектуры

### Package Diagram (Диаграмма пакетов)
**Уровень:** Модули  
**Показывает:** Организация пакетов и зависимости  
**Для кого:** Архитекторы, разработчики  
**Когда использовать:** Рефакторинг, code review

### Class Diagram (Диаграмма классов)
**Уровень:** Классы  
**Показывает:** Структура данных, методы, связи  
**Для кого:** Разработчики, аналитики  
**Когда использовать:** Разработка, изучение кода

### Sequence Diagrams (Диаграммы последовательности)
**Уровень:** Взаимодействие  
**Показывает:** Поток выполнения операций  
**Для кого:** Разработчики, QA  
**Когда использовать:** Отладка, оптимизация

## 📊 Статистика диаграмм

| Диаграмма | Элементов | Сложность | Размер |
|-----------|-----------|-----------|--------|
| Component | ~15 компонентов | Средняя | ~150 строк |
| Package | ~10 пакетов | Низкая | ~120 строк |
| Class | ~30 классов | Высокая | ~300 строк |
| Sequence (CRUD) | ~7 участников | Средняя | ~100 строк |
| Sequence (Ops) | ~5 участников | Средняя | ~200 строк |

## 🔗 Связанная документация

### В корне проекта:
- [README.md](../README.md) - Основное описание проекта
- [QUICK_START.md](../QUICK_START.md) - Быстрый старт
- [DEPLOYMENT.md](../DEPLOYMENT.md) - Инструкции по развертыванию

### Frontend:
- [frontend/START_FRONTEND.md](../frontend/START_FRONTEND.md) - Запуск фронтенда

### Backend:
- [wildfly-setup/SETUP_INSTRUCTIONS.md](../wildfly-setup/SETUP_INSTRUCTIONS.md) - Настройка WildFly

## 💡 Полезные советы

### Для новичков:
1. Начните с **DIAGRAMS_SUMMARY.md**
2. Просмотрите **Component Diagram**
3. Изучите **Package Diagram**
4. Детально разберите **Class Diagram**

### Для разработчиков:
1. Используйте **Class Diagram** при разработке фич
2. Обращайтесь к **Sequence Diagrams** при отладке
3. Проверяйте **Package Diagram** перед рефакторингом

### Для презентаций:
1. **Component Diagram** - для общего обзора
2. **Package Diagram** - для технических деталей
3. **Sequence Diagram** - для объяснения работы

## 🎓 Обучающие материалы

### PlantUML
- [Официальная документация](https://plantuml.com/)
- [Справочник по синтаксису](https://plantuml.com/guide)
- [Примеры диаграмм](https://real-world-plantuml.com/)

### UML
- [Основы UML](https://www.uml-diagrams.org/)
- [UML 2.5 спецификация](https://www.omg.org/spec/UML/2.5/)

## 🔄 Обновление диаграмм

При изменении кода обновите соответствующие диаграммы:

- ✅ Новая сущность → **Class Diagram**
- ✅ Новый пакет → **Package Diagram**
- ✅ Новый endpoint → **Class Diagram**, **Sequence Diagram**
- ✅ Изменение архитектуры → **Component Diagram**
- ✅ Новая операция → **Sequence Diagram**

## 📞 Контакты и поддержка

Если у вас есть вопросы по диаграммам или предложения по улучшению документации, создайте issue в репозитории проекта.

---

**Версия документации:** 1.0  
**Дата создания:** Декабрь 2025  
**Формат диаграмм:** PlantUML  
**Статус:** ✅ Актуально  

---

[🏠 Вернуться в корень проекта](../README.md) | [📊 Краткая сводка диаграмм](DIAGRAMS_SUMMARY.md) | [📖 Подробная документация](README.md)

