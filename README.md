# IT-Blog

---

Веб-приложение IT-блога на Spring Boot для управления статьями с REST API и расширенной функциональностью.

## 🚀 Функциональность

### REST API
- `GET /api/posts` - получить все статьи
- `GET /api/posts/{id}` - получить статью по ID
- `POST /api/posts` - создать статью
- `PUT /api/posts/{id}` - полное обновление статьи
- `PATCH /api/posts/{id}` - частичное обновление статьи
- `DELETE /api/posts/{id}` - удалить статью

### Дополнительные возможности
- 📝 **Автоматическое логирование** операций через AOP
- ⚡ **Частичное обновление** через PATCH запросы
- 🛡️ **Валидация данных** на уровне сервиса
- 📅 **Автоматическое форматирование дат** в читаемый формат
- 🔍 **Гибкий поиск** и обработка ошибок

## 🛠 Технологии

- **Java 17+**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **Spring MVC**
- **Spring AOP**
- **Lombok**
- **MapStruct**
- **PostgreSQL**
- **Maven**

## 📦 Структура проекта

### 🎮 Контроллеры (controllers/)
- **RestPostController.java** - REST API контроллер
  - `getPosts()` - получить все статьи (GET)
  - `getPostById()` - получить статью по ID (GET)
  - `createPost()` - создать статью (POST)
  - `updatePost()` - полное обновление (PUT)
  - `patchPost()` - частичное обновление (PATCH)
  - `deletePostById()` - удаление статьи (DELETE)

### 🛠️ Сервисы (services/)
- **PostService.java** - Сервис бизнес-логики
  - `getAllPosts()` - Получить все статьи
  - `getPostById()` - Найти статью по ID
  - `createPost()` - Создать статью
  - `updatePost()` - Полное обновление статьи
  - `partUpdatePost()` - Частичное обновление статьи
  - `deletePostById()` - Удалить статью
  - `findPostOrThrow()` - Вспомогательный метод поиска
  - `validatePostDto()` - Валидация DTO при создании/обновлении
  - `validatePartialPostDto()` - Валидация при частичном обновлении

### 💾 Репозитории (repos/)
- **PostRepo.java** - JPA репозиторий
  - `JpaRepository<Post, Long>` - Наследует стандартные CRUD операции

### 📊 Модели (models/)
- **Post.java** - Сущность статьи
  - `id` - Первичный ключ
  - `title` - Заголовок статьи (обязательное поле)
  - `description` - Краткое описание (обязательное поле)
  - `content` - Полное содержание (обязательное поле)
  - `createdAt` - Дата создания (автоматически устанавливается)

### 📨 DTO (dto/)
- **PostDto.java** - Data Transfer Object
  - `id` - ID статьи
  - `title` - Заголовок
  - `description` - Описание
  - `content` - Содержание
  - `createdAt` - Форматированная дата создания (dd MMMM yyyy, HH:mm)

### 🔄 Мапперы (mappers/)
- **PostMapper.java** - Маппер для преобразования
  - `dtoToPost()` - DTO → Сущность (автоматически устанавливает createdAt)
  - `postToDto()` - Сущность → DTO
  - `updatePostFromDto()` - Обновление Сущности из DTO (игнорирует null значения)

### 🚨 Исключения (exceptions/)
- **PostNotFoundException.java** - Исключение "Статья не найдена" (404)
- **PostValidationException.java** - Исключение валидации данных (400)

### 🎯 AOP Логирование (aop/)
- **LoggingAspect.java** - Аспект для логирования операций
  - Логирование всех операций сервиса
  - Информативные сообщения для разных методов

### 🎯 Главный класс
- **ItBlogApplication.java** - Основной класс Spring Boot приложения

### ⚙️ Конфигурация
- **application.properties** - Настройки Spring Boot и базы данных

## 🔧 Установка и запуск

### Требования
- Java 17 или выше
- Maven 3.6+
- PostgreSQL 12+

### Запуск приложения

1. **Клонировать репозиторий**
```bash
git clone https://github.com/your-username/IT-Blog.git
cd IT-Blog
```

2. **Создать базу данных в PostgreSQL**
```bash
CREATE DATABASE it_blog;
```

3. **Настроить подключение к БД**
Открыть `src/main/resources/application.properties` и проверить настройки:
```properties
spring.datasource.username=your_postgres_username
spring.datasource.password=your_postgres_password
```

4. **Сборка приложения**
```bash
mvn clean package
```

5. **Запуск приложения**
```bash
mvn spring-boot:run
```

6. **Доступ к приложению**
- REST API: http://localhost:8080/api/posts

## 📚 Использование API

### Получить все статьи
```bash
GET http://localhost:8080/api/posts
```

### Получить статью по ID
```bash
GET http://localhost:8080/api/posts/1
```

### Создать статью
```bash
POST http://localhost:8080/api/posts
Content-Type: application/json

{
    "title": "Новые возможности Java 17",
    "description": "Обзор новых функций в Java 17",
    "content": "Полное содержание статьи о новых возможностях Java 17..."
}
```

### Полное обновление статьи (PUT)
```bash
PUT http://localhost:8080/api/posts/1
Content-Type: application/json

{
    "title": "Обновленный заголовок",
    "description": "Обновленное описание",
    "content": "Обновленное содержание статьи..."
}
```

### Частичное обновление статьи (PATCH)
```bash
PATCH http://localhost:8080/api/posts/1
Content-Type: application/json

{
    "title": "Только новый заголовок"
}
```

### Удалить статью
```bash
DELETE http://localhost:8080/api/posts/1
```

## 🚨 Обработка ошибок

### Исключения
- `PostNotFoundException` - статья не найдена (404)
- `PostValidationException` - ошибка валидации данных (400)

### HTTP статусы
- `200 OK` - успешный запрос
- `201 Created` - успешное создание
- `204 No Content` - успешное удаление
- `400 Bad Request` - ошибка валидации данных
- `404 Not Found` - статья не найдена

## 🔍 Логирование

Приложение использует AOP для автоматического логирования всех операций:

- 📋 **Получение всех статей** - "Все посты получены"
- 🔍 **Поиск по ID** - "Пост с ID {id} найден"
- ➕ **Создание статьи** - "Пост '{название}' создан"
- ✏️ **Обновление статьи** - "Пост с ID {id} обновлен"
- 🗑️ **Удаление статьи** - "Пост с ID {id} удален"
