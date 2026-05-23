# Лабораторные работы — Java + Maven + Spring

---

## Лабораторная работа №1

**Цель:** настройка окружения и подготовка рабочего места для последующих работ.

### Стек

Java + Maven + Spring

---

### Настройка JDK

Для запуска Java-приложений необходимо настроить Java Development Kit.

**Windows (x64, .MSI):**
Скачать установщик: https://adoptium.net/temurin/releases/?version=21&os=any&arch=any

После установки перезагрузить ПК и проверить в терминале:
```bash
java -version
```

**macOS (SDKMAN):**
Установить SDKMAN: https://sdkman.io/ (работает на Intel и Apple Silicon)

После установки перезапустить терминал и выполнить:
```bash
sdk install java 21.0.9-tem
```

---

### Настройка Maven

Maven необходим для сборки проекта из нескольких Java-файлов.

**Windows:**
Скачать: https://dlcdn.apache.org/maven/maven-3/3.9.12/binaries/apache-maven-3.9.12-bin.zip

После скачивания:
1. Распаковать архив и поместить в папку без кириллицы в пути, например `C:/Maven`.
2. Прописать путь до бинарника в переменную среды `PATH`.
3. Перезагрузить компьютер.

Подробная инструкция: https://lumpics.ru/maven-install-in-windows-10/#_2__Maven

Проверить установку:
```bash
mvn --version
```

**macOS (SDKMAN):**
```bash
sdk install maven 3.9.12
```
После этого перезапустить терминал и проверить командой `mvn --version`.

---

### Настройка среды разработки

Можно использовать любую удобную IDE. Рекомендуется IDEA или OpenIDE: https://openide.ru/

---

### Настройка Git

Код рекомендуется хранить в удалённом приватном репозитории. Поддерживаемые платформы: GitLab, GitHub, GitVerse. Репозиторий должен быть **приватным** и доступным только вам.

---

### Задание №1

Настроить окружение, создать проект, запустить Spring Boot приложение в IDE и создать первый эндпоинт.

**Параметры проекта:**
- `groupId`: `ru.omstu`
- `artifactId`: `fitprogwork`

**Версии зависимостей:**
- Spring Boot: `3.5.9`
- Spring Core: `6.2.12`

**Полезные ссылки:**
- Репозиторий зависимостей: https://mvnrepository.com/repos/central
- Web-стартер: https://mvnrepository.com/artifact/org.springframework.boot/spring-boot-starter-web/3.5.9
- Туториал Spring Boot: https://docs.spring.io/spring-boot/tutorial/first-application/#getting-started.first-application.code

**Процесс сдачи:**
- Сдача проходит **очно**.
- Перед проверкой подготовить merge request с изменениями в ветку `master` (или `main`) и демонстрацию работы.

**Контакты:** n06k@mail.ru

**Таблица оценок:** https://docs.google.com/spreadsheets/d/1M0kwcaCNdDarRcIdekzVOquA9zIcD-0JzepkrlHh-WM

---

## Лабораторная работа №2

**Цель:** знакомство с языком программирования Java (без использования Spring).

---

### Задание

Разработать Java-приложение, которое получает данные из файлов форматов **JSON** и **XML**, расположенных в каталоге `resources`, по указанному пути.

**Архитектурные требования:**
- Общий интерфейс для получения данных.
- Две реализации интерфейса: для JSON и для XML.
- Получение конкретной реализации — через **фабрику**.
- Разрешается использование сторонних библиотек: Jackson, JAXB и т.д.
- Приложение можно запускать через IDEA с функцией `main`.

Примеры файлов должны располагаться в папке `src/main/resources`.

---

### Пример JSON

```json
{
  "id": 1,
  "name": "Иван Иванов",
  "email": "ivan.ivanov@example.com",
  "skills": [
    "Java",
    "SQL",
    "Git"
  ],
  "relation": [
    {
      "id": 2,
      "name": "Петр Иванов",
      "status": "брат"
    },
    {
      "id": 3,
      "name": "Анастасия Иванова",
      "status": "сестра"
    }
  ]
}
```

**Примеры запросов:**
- Путь `/name` → `"Иван Иванов"`
- Путь `/relation/[1]/name` → `"Анастасия Иванова"`

---

### Пример XML

```xml
<?xml version="1.0" encoding="UTF-8" ?>
<root>
  <id>1</id>
  <name>Иван Иванов</name>
  <email>ivan.ivanov@example.com</email>
  <skills>Java</skills>
  <skills>SQL</skills>
  <skills>Git</skills>
  <relation>
    <id>2</id>
    <name>Петр Иванов</name>
    <status>брат</status>
  </relation>
  <relation>
    <id>3</id>
    <name>Анастасия Иванова</name>
    <status>сестра</status>
  </relation>
</root>
```

Формат строки для пути до поля — такой же, как и для JSON.

---

## Лабораторная работа №3

**Цель:** знакомство с бинами Spring, начало работы с REST-контроллерами.

Работа выполняется **на основе кода ЛР №2**.

---

### Задание

Создать Spring-приложение, которое:

**1. Принимает POST-запрос** в `DataExtractorController` по адресу `/api/data/extract`.

Тело запроса (JSON) содержит поля:
- `type` — тип данных: `xml`, `json` или `yaml`
- `data` — строка в формате JSON, XML или YAML
- `path` — путь до извлекаемого значения

В параметрах метода контроллера должен быть Java-объект с полями типа `String`.

**2. Обрабатывает данные** в отдельном сервисе `DataExtractorService`.
- Добавить новую реализацию для обработки YAML.
- Каждая реализация для своего формата — отдельный бин, инжектируемый через `@Autowired` или `@Qualifier`.
- **Запрещено** использовать `if` / `switch` при выборе обработчика. Рекомендуется использовать `Map` и выбор реализации по типу.

**3. Возвращает JSON-ответ** клиенту:
- При успехе — объект с полем `value`.
- При ошибке — объект с полем `error` и описанием ошибки.

---

### Пример запроса

```json
{
  "type": "json",
  "data": "{ \"user\": { \"name\": \"Alex\" } }",
  "path": "user/name"
}
```

### Пример ответа

```json
{
  "value": "Alex"
}
```

---

### Пример YAML-файла

```yaml
id: 1
name: Иван Иванов
email: ivan.ivanov@example.com
skills:
  - Java
  - SQL
  - Git
relation:
  - id: 2
    name: Петр Иванов
    status: брат
  - id: 3
    name: Анастасия Иванова
    status: сестра
```

Для отправки POST-запроса можно использовать Postman, Insomnia, плагин в IDEA или `curl`.

---

### Полезные ссылки

1. https://www.baeldung.com/java-snake-yaml
2. https://www.baeldung.com/spring-request-response-body
3. https://www.baeldung.com/spring-qualifier-annotation

---

## Лабораторная работа №4

**Цель:** ручное кеширование запросов, написание Unit-тестов на Spring.

Работа выполняется **на основе ЛР №3**.

---

### Задание 1 — Кеширование запросов

Реализовать сервис кеширования запросов в рамках работы приложения (кеш может очищаться п��и перезапуске).

**Логика работы:**
- Если запрос поступает впервые — обрабатывается стандартно, результат сохраняется в кеш.
- Если запрос с идентичными полями поступает повторно — результат берётся из кеша без повторной обработки.

Для демонстрации работы необходимо добавить **логи** в сервис кеширования.

**Пример запроса:**
```json
{
  "type": "json",
  "data": "{ \"user\": { \"name\": \"Alex\" } }",
  "path": "user/name"
}
```

---

### Задание 2 — Тесты

Написать Spring Boot тесты на контроллеры и сервисы с использованием `@Autowired` для инъектирования бинов в тестовый класс.

**Тесты должны проверять:**
- Что при отправке определённого типа файла выбирается нужная реализация.
- Что сервис кеширования работает корректно.

Также написать простые **Unit-тесты** для проверки методов парсинга JSON, XML и YAML.

**Дополнительно:** обновить версии Spring-зависимостей до последней версии `3.x`.

---

### Полезные ссылки

1. https://mvnrepository.com/artifact/org.springframework.boot/spring-boot-starter-test
2. https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter/5.14.3
3. https://www.baeldung.com/spring-boot-testing
4. https://www.baeldung.com/java-unit-testing-best-practices

---

## Лабораторная работа №5

**Цель:** работа с базой данных и планировщиком.

Работа выполняется **на основе ЛР №4**.

---

### Задание 1 — Подключение БД для кеширования

Работа ведётся с **JPA** и in-memory БД **HSQLDB** (чтобы не настраивать PostgreSQL).

**Шаги:**
1. Скопировать конфигурационный файл `JpaConfig` (см. ниже) в проект.
2. Все классы для работы с БД размещать в пакете `ru.omstu.figprogwork.db`.
3. Создать **JPA-сущность** — она же будет таблицей кеша в БД. Поля, ключи и т.д. продумать самостоятельно.
4. Создать **JPA-репозиторий** для сохранения и удаления записей кеша.
5. Сервис для работы с БД должен реализовывать **тот же интерфейс**, что и сервис из ЛР №4 (хранение в `Map`). Новые методы реализовывать в обеих реализациях.

**Дополнительные зависимости:**
1. https://mvnrepository.com/artifact/org.springframework.data/spring-data-jpa
2. https://mvnrepository.com/artifact/org.springframework/spring-orm
3. https://mvnrepository.com/artifact/org.hsqldb/hsqldb
4. https://mvnrepository.com/artifact/org.eclipse.persistence/eclipselink

**Полезные ссылки:**
1. https://www.baeldung.com/the-persistence-layer-with-spring-data-jpa
2. https://www.baeldung.com/jpa-entities
3. https://www.baeldung.com/jpa-entity-lifecycle-events
4. https://www.baeldung.com/spring-eclipselink
5. https://habr.com/ru/articles/265061/

---

### Задание 2 — Планировщик очистки записей

Настроить **два планировщика**:

1. Запускается каждые **30 секунд** — удаляет из таблицы кеша все записи, созданные более **60 секунд назад**.
2. Запускается каждое **воскресенье** — полностью очищает таблицу кеша.

Также предусмотреть завершение коннекта к БД в случае ошибки во время выполнения планировщика.

**Полезные ссылки:**
1. https://www.baeldung.com/spring-scheduled-tasks

---

### Замечания

1. Миграции (Flyway и т.п.) в этой работе не рассматриваются — тема вынесена за рамки.
2. В качестве ORM используется **EclipseLink** — он нагляднее для демонстрации. В реальных проектах чаще используют Hibernate или Spring Data JPA.
3. По желанию можно вместо HSQLDB подключить **PostgreSQL** — это позволит наблюдать изменения в БД в реальном времени.
4. Дополнительно рекомендуется изучить тему транзакций: https://www.baeldung.com/spring-transactional-propagation-isolation

---

### Конфигурационный файл `JpaConfig`

```java
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "ru.omstu.figprogwork.db")
public class JpaConfig {

    @Bean
    public DataSource dataSource(
            @Value("${db.url}") String url,
            @Value("${db.username}") String user,
            @Value("${db.password}") String password
    ) {
        DriverManagerDataSource dataSource = new DriverManagerDataSource(url, user, password);
        dataSource.setDriverClassName("org.hsqldb.jdbcDriver");
        return dataSource;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource) {
        EclipseLinkJpaVendorAdapter jpaVendorAdapter = new EclipseLinkJpaVendorAdapter();
        jpaVendorAdapter.setDatabase(Database.HSQL);
        jpaVendorAdapter.setGenerateDdl(true);
        jpaVendorAdapter.setShowSql(true);

        LocalContainerEntityManagerFactoryBean entityManagerFactory =
                new LocalContainerEntityManagerFactoryBean();
        entityManagerFactory.setDataSource(dataSource);
        entityManagerFactory.setJpaVendorAdapter(jpaVendorAdapter);
        entityManagerFactory.setPackagesToScan("ru.omstu.figprogwork.db");
        return entityManagerFactory;
    }

    @Bean
    public PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
```

---

### Файл `application.properties`

```properties
db.url=jdbc:hsqldb:mem:testdb
db.username=sa
db.password=
```