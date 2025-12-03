# Запуск Angular Frontend

## Быстрый старт (режим разработки)

### 1. Установите зависимости (первый раз)
```bash
cd frontend
npm install
```

### 2. Запустите dev-сервер
```bash
npm start
```

Приложение будет доступно на: **http://localhost:4200**

### 3. Убедитесь, что backend запущен
Backend должен быть запущен на `http://localhost:8080/lab1/api`

## Режимы работы

### Development Mode (для разработки)
```bash
cd frontend
npm start
# или
ng serve
```

**Особенности:**
- Hot reload - изменения применяются автоматически
- Открывается на http://localhost:4200
- API запросы автоматически проксируются на backend (настроено в proxy.conf.json)
- Source maps для отладки

### Production Build (для деплоя)
```bash
cd frontend
npm run build
# или
ng build --configuration production
```

**Результат:**
- Файлы создаются в `frontend/dist/frontend/browser/`
- Минифицированный и оптимизированный код
- Gradle автоматически включает их в WAR файл

## Структура проекта

```
frontend/
├── src/
│   ├── app/
│   │   ├── component/           # Компоненты
│   │   │   ├── organization-table/
│   │   │   ├── organization-form/
│   │   │   ├── organization-view/
│   │   │   ├── organization-operations/
│   │   │   ├── login/
│   │   │   └── register/
│   │   ├── service/             # Сервисы
│   │   │   ├── organization.service.ts
│   │   │   ├── auth.service.ts
│   │   │   └── ...
│   │   ├── guard/               # Route guards
│   │   ├── interceptor/         # HTTP interceptors
│   │   └── json.ts             # TypeScript интерфейсы
│   ├── environments/           # Конфигурация окружения
│   └── proxy.conf.json        # Proxy для dev режима
├── angular.json               # Конфигурация Angular
├── package.json              # Зависимости
└── tsconfig.json            # TypeScript конфигурация
```

## Доступные команды

```bash
# Запуск dev сервера
npm start

# Сборка для production
npm run build

# Запуск тестов
npm test

# Проверка линтера
npm run lint

# Обновление зависимостей
npm update
```

## Конфигурация

### Изменение URL backend

Отредактируйте `frontend/src/environments/environment.ts`:

**Для разработки:**
```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/lab1/api'
};
```

**Для production:**
```typescript
export const environment = {
  production: true,
  apiUrl: '/lab1/api'  // Относительный путь
};
```

### Настройка proxy (для dev режима)

Файл `proxy.conf.json`:
```json
{
  "/lab1/api": {
    "target": "http://localhost:8080",
    "secure": false,
    "changeOrigin": true
  }
}
```

## Решение проблем

### Ошибка: "Cannot find module '@angular/core'"
```bash
cd frontend
rm -rf node_modules package-lock.json
npm install
```

### Ошибка: "Port 4200 is already in use"
```bash
# Запустите на другом порту
ng serve --port 4300
```

### Backend недоступен (CORS ошибки)
- Убедитесь, что backend запущен на localhost:8080
- Проверьте proxy.conf.json
- Перезапустите dev сервер

### WebSocket не подключается
В режиме разработки убедитесь, что используете правильный URL:
```typescript
// В компоненте
const wsUrl = 'ws://localhost:8080/lab1/ws/organizations';
```

## Полный цикл разработки

1. **Запустите backend** (WildFly с lab1.war)
   ```bash
   # Backend будет на localhost:8080
   ```

2. **Запустите frontend** (dev режим)
   ```bash
   cd frontend
   npm start
   # Frontend будет на localhost:4200
   ```

3. **Откройте браузер:** http://localhost:4200

4. **Разрабатывайте с hot-reload!**
   - Изменения в `.ts`, `.html`, `.css` применяются автоматически
   - Браузер перезагружается сам

## Сборка для деплоя

Когда готовы к деплою:

```bash
# 1. Соберите frontend
cd frontend
npm run build
cd ..

# 2. Соберите WAR (включает frontend автоматически)
gradle build

# 3. Разверните
copy build\libs\lab1.war C:\путь\к\wildfly\standalone\deployments\
```

## Важные замечания

- **В production** (WAR файл): frontend доступен на http://localhost:8080/lab1/
- **В development**: frontend на http://localhost:4200, backend на http://localhost:8080
- Proxy автоматически перенаправляет API запросы с 4200 на 8080
- WebSocket работает напрямую с backend (ws://localhost:8080)



