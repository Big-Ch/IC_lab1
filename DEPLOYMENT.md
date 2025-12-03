# Инструкция по развертыванию системы управления организациями

## Требования

- Java 11 или выше
- PostgreSQL 12 или выше
- Сервер приложений WildFly 27+ или Payara Server 6+
- Gradle 7+ (для сборки)

## Шаг 1: Настройка базы данных PostgreSQL

### На кафедральном сервере (pg)

По заданию используется:
- Хост: `pg`
- База данных: `studs`
- Имя пользователя/пароль: ваши учетные данные для сервера

База данных будет автоматически создана при первом запуске благодаря EclipseLink.

### Локальная настройка (для разработки)

```sql
-- Подключитесь к PostgreSQL
psql -U postgres

-- Создайте базу данных
CREATE DATABASE organizations_db;

-- Создайте пользователя (опционально)
CREATE USER orguser WITH PASSWORD 'password';
GRANT ALL PRIVILEGES ON DATABASE organizations_db TO orguser;
```

## Шаг 2: Настройка сервера приложений

### Вариант A: WildFly

1. **Скачайте WildFly**
   ```bash
   wget https://github.com/wildfly/wildfly/releases/download/27.0.1.Final/wildfly-27.0.1.Final.zip
   unzip wildfly-27.0.1.Final.zip
   cd wildfly-27.0.1.Final
   ```

2. **Добавьте PostgreSQL JDBC драйвер**
   
   Скачайте драйвер PostgreSQL:
   ```bash
   wget https://jdbc.postgresql.org/download/postgresql-42.6.0.jar -O standalone/deployments/postgresql-42.6.0.jar
   ```

3. **Настройте DataSource**
   
   Запустите WildFly:
   ```bash
   bin/standalone.sh  # Linux/Mac
   bin\standalone.bat # Windows
   ```
   
   В другом терминале выполните команды через CLI:
   ```bash
   bin/jboss-cli.sh --connect  # Linux/Mac
   bin\jboss-cli.bat --connect # Windows
   ```
   
   Выполните команды:
   ```
   # Для кафедрального сервера
   /subsystem=datasources/jdbc-driver=postgresql:add(driver-name=postgresql,driver-module-name=org.postgresql,driver-class-name=org.postgresql.Driver)
   
   data-source add --name=PostgresDS --jndi-name=java:jboss/datasources/PostgresDS --driver-name=postgresql --connection-url=jdbc:postgresql://pg:5432/studs --user-name=ВАШ_ЛОГИН --password=ВАШ_ПАРОЛЬ --validate-on-match=true --background-validation=false --valid-connection-checker-class-name=org.jboss.jca.adapters.jdbc.extensions.postgres.PostgreSQLValidConnectionChecker --exception-sorter-class-name=org.jboss.jca.adapters.jdbc.extensions.postgres.PostgreSQLExceptionSorter
   
   # Или для локальной БД
   data-source add --name=PostgresDS --jndi-name=java:jboss/datasources/PostgresDS --driver-name=postgresql --connection-url=jdbc:postgresql://localhost:5432/organizations_db --user-name=orguser --password=password --validate-on-match=true --background-validation=false --valid-connection-checker-class-name=org.jboss.jca.adapters.jdbc.extensions.postgres.PostgreSQLValidConnectionChecker --exception-sorter-class-name=org.jboss.jca.adapters.jdbc.extensions.postgres.PostgreSQLExceptionSorter
   ```

### Вариант B: Payara Server

1. **Скачайте Payara**
   ```bash
   wget https://repo1.maven.org/maven2/fish/payara/distributions/payara/6.2023.9/payara-6.2023.9.zip
   unzip payara-6.2023.9.zip
   cd payara6
   ```

2. **Запустите Payara**
   ```bash
   bin/asadmin start-domain
   ```

3. **Настройте DataSource через Admin Console**
   
   Откройте браузер: http://localhost:4848
   
   Или через CLI:
   ```bash
   # Добавьте JDBC Connection Pool
   bin/asadmin create-jdbc-connection-pool --datasourceclassname org.postgresql.ds.PGSimpleDataSource --restype javax.sql.DataSource --property user=ВАШ_ЛОГИН:password=ВАШ_ПАРОЛЬ:serverName=pg:portNumber=5432:databaseName=studs PostgresPool
   
   # Создайте JDBC Resource
   bin/asadmin create-jdbc-resource --connectionpoolid PostgresPool java:jboss/datasources/PostgresDS
   ```

## Шаг 3: Сборка приложения

1. **Соберите frontend**
   ```bash
   cd frontend
   npm install
   npm run build
   cd ..
   ```

2. **Соберите WAR файл**
   ```bash
   ./gradlew clean build
   # или на Windows
   gradlew.bat clean build
   ```
   
   WAR файл будет создан в `build/libs/lab1.war`

## Шаг 4: Развертывание

### WildFly

**Способ 1: Через папку deployments**
```bash
cp build/libs/lab1.war /путь/к/wildfly/standalone/deployments/
```

**Способ 2: Через CLI**
```bash
bin/jboss-cli.sh --connect
deploy /полный/путь/к/build/libs/lab1.war
```

**Способ 3: Через Admin Console**
- Откройте http://localhost:9990
- Перейдите в Deployments
- Нажмите "Add" и загрузите WAR файл

### Payara

**Способ 1: Через autodeploy**
```bash
cp build/libs/lab1.war /путь/к/payara6/glassfish/domains/domain1/autodeploy/
```

**Способ 2: Через CLI**
```bash
bin/asadmin deploy build/libs/lab1.war
```

**Способ 3: Через Admin Console**
- Откройте http://localhost:4848
- Перейдите в Applications
- Нажмите "Deploy" и загрузите WAR файл

## Шаг 5: Проверка развертывания

1. **Проверьте доступность приложения**
   ```
   http://localhost:8080/lab1/
   ```

2. **Проверьте REST API**
   ```
   http://localhost:8080/lab1/api/organizations
   ```

3. **Проверьте WebSocket**
   ```
   ws://localhost:8080/lab1/ws/organizations
   ```

## Настройка для production

### 1. Измените URL в environment.ts

Отредактируйте `frontend/src/environments/environment.ts`:
```typescript
export const environment = {
  production: true,
  apiUrl: 'https://ваш-домен.ru/lab1/api'
};
```

Пересоберите frontend после изменения.

### 2. Настройте HTTPS (для production)

#### WildFly
```bash
keytool -genkey -alias server -keyalg RSA -keystore server.keystore
```

Добавьте в standalone.xml:
```xml
<security-realm name="SSLRealm">
    <server-identities>
        <ssl>
            <keystore path="server.keystore" keystore-password="password"/>
        </ssl>
    </server-identities>
</security-realm>
```

### 3. Настройте переменные окружения

Создайте файл `.env` в корне проекта:
```
DB_HOST=pg
DB_PORT=5432
DB_NAME=studs
DB_USER=ваш_логин
DB_PASSWORD=ваш_пароль
JWT_SECRET=ваш_секретный_ключ
```

## Развертывание на кафедральном сервере

1. **Подключитесь к серверу**
   ```bash
   ssh ваш_логин@se.ifmo.ru
   # или
   ssh ваш_логин@helios.se.ifmo.ru
   ```

2. **Загрузите WAR файл**
   ```bash
   scp build/libs/lab1.war ваш_логин@se.ifmo.ru:~/
   ```

3. **Разверните через WildFly на сервере**
   
   Обычно на кафедральном сервере уже настроен WildFly. Следуйте инструкциям преподавателя для развертывания.

## Проблемы и решения

### Ошибка подключения к БД
- Проверьте, что PostgreSQL запущен
- Проверьте правильность connection URL
- Проверьте имя пользователя и пароль

### Ошибка JNDI lookup
- Убедитесь, что JNDI имя совпадает: `java:jboss/datasources/PostgresDS`
- Проверьте, что DataSource создан и активен

### WebSocket не работает
- Проверьте, что порт не заблокирован firewall
- Для production используйте wss:// вместо ws://

### 404 Not Found
- Проверьте контекстный путь приложения (должен быть `/lab1`)
- Проверьте, что frontend собран и включен в WAR

## Логи

### WildFly
```bash
tail -f standalone/log/server.log
```

### Payara
```bash
tail -f glassfish/domains/domain1/logs/server.log
```

## Остановка и удаление

### WildFly
```bash
# Остановка
bin/jboss-cli.sh --connect command=:shutdown

# Удаление приложения
bin/jboss-cli.sh --connect
undeploy lab1.war
```

### Payara
```bash
# Остановка
bin/asadmin stop-domain

# Удаление приложения
bin/asadmin undeploy lab1
```

