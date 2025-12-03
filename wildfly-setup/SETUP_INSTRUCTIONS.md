# Настройка WildFly для проекта с PostgreSQL 42.7.0

## Шаг 1: Установка PostgreSQL JDBC драйвера

### Вариант A: Как модуль (рекомендуется)

1. **Создайте структуру папок:**
   ```powershell
   # Для Windows
   mkdir "C:\путь\к\wildfly\modules\org\postgresql\main"
   
   # Для Linux/Mac
   mkdir -p /путь/к/wildfly/modules/org/postgresql/main
   ```

2. **Скопируйте файлы:**
   - Скопируйте `postgresql-42.7.0.jar` в созданную папку
   - Скопируйте файл `module.xml` (из этой папки) в ту же директорию

3. **Структура должна выглядеть так:**
   ```
   wildfly/
   └── modules/
       └── org/
           └── postgresql/
               └── main/
                   ├── postgresql-42.7.0.jar
                   └── module.xml
   ```

### Вариант B: Как deployment (для быстрого тестирования)

Просто скопируйте JAR в deployments:
```powershell
copy postgresql-42.7.0.jar C:\путь\к\wildfly\standalone\deployments\
```

## Шаг 2: Создайте базу данных PostgreSQL

```bash
# Подключитесь к PostgreSQL
psql -U postgres

# Создайте базу данных
CREATE DATABASE organizations_db;

# Выйдите
\q
```

## Шаг 3: Настройте DataSource

### Запустите WildFly
```powershell
cd C:\путь\к\wildfly
bin\standalone.bat  # Windows
# или
bin/standalone.sh   # Linux/Mac
```

### Настройте через CLI

В новом терминале:
```powershell
cd C:\путь\к\wildfly
bin\jboss-cli.bat --connect  # Windows
# или
bin/jboss-cli.sh --connect   # Linux/Mac
```

Выполните команды:

#### Для локальной разработки:
```
/subsystem=datasources/jdbc-driver=postgresql:add(driver-name=postgresql,driver-module-name=org.postgresql,driver-class-name=org.postgresql.Driver)

data-source add --name=PostgresDS --jndi-name=java:jboss/datasources/PostgresDS --driver-name=postgresql --connection-url=jdbc:postgresql://localhost:5432/organizations_db --user-name=postgres --password=postgres --validate-on-match=true --background-validation=false --valid-connection-checker-class-name=org.jboss.jca.adapters.jdbc.extensions.postgres.PostgreSQLValidConnectionChecker --exception-sorter-class-name=org.jboss.jca.adapters.jdbc.extensions.postgres.PostgreSQLExceptionSorter

/subsystem=datasources/data-source=PostgresDS:test-connection-in-pool
```

#### Для сервера helios.se.ifmo.ru (замените ВАШ_ЛОГИН и ВАШ_ПАРОЛЬ):
```
/subsystem=datasources/jdbc-driver=postgresql:add(driver-name=postgresql,driver-module-name=org.postgresql,driver-class-name=org.postgresql.Driver)

data-source add --name=PostgresDS --jndi-name=java:jboss/datasources/PostgresDS --driver-name=postgresql --connection-url=jdbc:postgresql://pg:5432/studs --user-name=ВАШ_ЛОГИН --password=ВАШ_ПАРОЛЬ --validate-on-match=true --background-validation=false --valid-connection-checker-class-name=org.jboss.jca.adapters.jdbc.extensions.postgres.PostgreSQLValidConnectionChecker --exception-sorter-class-name=org.jboss.jca.adapters.jdbc.extensions.postgres.PostgreSQLExceptionSorter

/subsystem=datasources/data-source=PostgresDS:test-connection-in-pool
```

**Важно:** Если видите сообщение "outcome" => "success", значит всё настроено правильно!

## Шаг 4: Разверните приложение

```powershell
# Скопируйте WAR файл
copy build\libs\lab1.war C:\путь\к\wildfly\standalone\deployments\

# Или через CLI:
deploy C:\Users\vccha\Desktop\IC\alt\informational-systems-lab1\build\libs\lab1.war
```

## Проверка

1. **Откройте приложение:** http://localhost:8080/lab1/
2. **Проверьте API:** http://localhost:8080/lab1/api/organizations
3. **Проверьте логи:** `wildfly/standalone/log/server.log`

## Устранение проблем

### Ошибка: "Required services that are not installed"
- Убедитесь, что DataSource создан: `data-source read-resource --name=PostgresDS`
- JNDI имя должно быть точно: `java:jboss/datasources/PostgresDS`

### Ошибка: "Connection refused"
- Проверьте, что PostgreSQL запущен
- Проверьте connection-url (хост, порт, имя БД)

### Ошибка: "Authentication failed"
- Проверьте имя пользователя и пароль
- Убедитесь, что пользователь имеет доступ к БД

### Ошибка драйвера
- Убедитесь, что `postgresql-42.7.0.jar` находится в правильной папке
- Проверьте, что `module.xml` указывает правильное имя JAR файла
- Перезапустите WildFly после добавления модуля

## Полезные команды CLI

```bash
# Просмотр всех DataSource
/subsystem=datasources:read-children-names(child-type=data-source)

# Просмотр информации о DataSource
/subsystem=datasources/data-source=PostgresDS:read-resource

# Тест подключения
/subsystem=datasources/data-source=PostgresDS:test-connection-in-pool

# Удаление DataSource (если нужно переделать)
data-source remove --name=PostgresDS

# Просмотр развернутых приложений
deployment-info

# Перезагрузка сервера
reload
```

## Альтернатива: Admin Console

1. Откройте http://localhost:9990
2. Войдите (создайте пользователя через `bin/add-user.bat`)
3. **Configuration** → **Subsystems** → **Datasources & Drivers**
4. **Add Datasource** → выберите PostgreSQL
5. Следуйте мастеру настройки

