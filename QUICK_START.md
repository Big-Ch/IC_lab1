# 🚀 Быстрый старт

## Запуск проекта за 5 минут

### Вариант 1: Production режим (всё в одном)

**Шаг 1: Соберите проект**
```bash
gradle build
```

**Шаг 2: Разверните WAR на WildFly**
```bash
copy build\libs\lab1.war C:\путь\к\wildfly\standalone\deployments\
```

**Шаг 3: Откройте приложение**
```
http://localhost:8080/lab1/
```

✅ Frontend и Backend работают вместе!

---

### Вариант 2: Development режим (с hot-reload)

**Терминал 1: Backend (WildFly)**
```bash
cd C:\путь\к\wildfly
bin\standalone.bat
```

Разверните WAR для backend API:
```bash
copy build\libs\lab1.war C:\путь\к\wildfly\standalone\deployments\
```

**Терминал 2: Frontend (Angular)**
```bash
cd frontend
npm install   # Только первый раз
npm start
```

**Откройте браузер:**
```
http://localhost:4200
```

✅ Изменения в коде применяются автоматически!

---

## Что запущено?

### Production (Вариант 1):
- **Backend API:** http://localhost:8080/lab1/api
- **Frontend:** http://localhost:8080/lab1/
- **WebSocket:** ws://localhost:8080/lab1/ws/organizations
- **Всё работает из одного WAR файла**

### Development (Вариант 2):
- **Backend API:** http://localhost:8080/lab1/api
- **Frontend Dev Server:** http://localhost:4200
- **WebSocket:** ws://localhost:8080/lab1/ws/organizations
- **Hot reload для frontend разработки**

---

## Первый запуск: Checklist

### Backend (обязательно)
- [ ] PostgreSQL запущен
- [ ] База данных создана (`organizations_db` или `studs`)
- [ ] WildFly настроен (DataSource добавлен)
- [ ] PostgreSQL драйвер установлен в WildFly
- [ ] WAR файл развернут

### Frontend (для разработки)
- [ ] Node.js установлен (версия 18+)
- [ ] `npm install` выполнен
- [ ] Backend запущен и доступен
- [ ] `npm start` запущен

---

## Быстрые команды

### Сборка
```bash
# Только backend
gradle war

# Всё (backend + frontend)
gradle build

# Только frontend
cd frontend && npm run build
```

### Разработка
```bash
# Frontend dev server
cd frontend && npm start

# Пересборка при изменениях backend
gradle build -x test
```

### Очистка
```bash
# Очистить сборку
gradle clean

# Очистить node_modules
cd frontend && rm -rf node_modules && npm install
```

---

## Структура URL

| Путь | Описание | Режим |
|------|----------|-------|
| http://localhost:8080/lab1/ | Главная страница | Production |
| http://localhost:8080/lab1/api/organizations | REST API | Production/Dev |
| http://localhost:4200 | Frontend dev server | Development |
| ws://localhost:8080/lab1/ws/organizations | WebSocket | Production/Dev |

---

## Следующие шаги

1. **Зарегистрируйтесь:** http://localhost:8080/lab1/ → Register
2. **Войдите в систему:** Login
3. **Создайте организацию:** Organizations → Create Organization
4. **Попробуйте операции:** Operations

---

## Нужна помощь?

- **Backend настройка:** см. `wildfly-setup/SETUP_INSTRUCTIONS.md`
- **Frontend разработка:** см. `frontend/START_FRONTEND.md`
- **Полная документация:** см. `DEPLOYMENT.md`
- **README:** см. `README.md`



