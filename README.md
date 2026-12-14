# test-green

Тестовое задание: HTML-страница для вызова методов GREEN-API  
`getSettings`, `getStateInstance`, `sendMessage`, `sendFileByUrl`.

## Стек

Java 17, Spring Boot 3, статический HTML/CSS/JS, Docker.

Бэкенд проксирует запросы к GREEN-API (`RestClient`). Базовый URL задаётся через `GREEN_API_URL` (по умолчанию `https://api.green-api.com`).

## Запуск

```bash
mvn spring-boot:run
```

http://localhost:8080

```bash
docker build -t test-green .
docker run --rm -p 8080:8080 -e PORT=8080 test-green
```
