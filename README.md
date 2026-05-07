# Calculator

REST API калькулятор на Spring Boot 3 с браузерным UI.

## Возможности

- Арифметические операции: сложение, вычитание, умножение, деление
- Дополнительные операции: остаток от деления, возведение в степень, квадратный корень
- Браузерный интерфейс с историей вычислений
- Поддержка ввода с клавиатуры
- Интерактивная документация API (Swagger UI)

## Стек

| Технология | Версия | Назначение |
|---|---|---|
| Java | 21 | Язык программирования |
| Spring Boot | 3.4.5 | Фреймворк приложения |
| Spring Web | — | REST API |
| Spring Validation | — | Валидация входных данных |
| Spring Actuator | — | Health/metrics эндпоинты |
| springdoc-openapi | 2.8.8 | Swagger UI / документация API |
| Lombok | — | Устранение boilerplate-кода |
| JUnit 5 | — | Unit и интеграционные тесты |
| Mockito | — | Моки в тестах |
| Maven | 3.8+ | Сборка проекта |

## Структура проекта

```
src/
├── main/
│   ├── java/com/calculator/
│   │   ├── CalculatorApplication.java
│   │   ├── controller/
│   │   │   └── CalculatorController.java   # REST эндпоинты
│   │   ├── service/
│   │   │   ├── CalculatorService.java      # Интерфейс
│   │   │   └── impl/
│   │   │       └── CalculatorServiceImpl.java
│   │   ├── dto/
│   │   │   ├── enums/Operation.java        # ADD SUBTRACT MULTIPLY DIVIDE MODULO POWER
│   │   │   ├── CalculationRequest.java
│   │   │   ├── CalculationResponse.java
│   │   │   └── ErrorResponse.java
│   │   └── exception/
│   │       ├── CalculatorException.java
│   │       └── GlobalExceptionHandler.java
│   └── resources/
│       ├── application.yml
│       └── static/
│           └── index.html                  # Браузерный UI
└── test/
    └── java/com/calculator/
        ├── controller/
        │   └── CalculatorControllerTest.java
        └── service/
            └── CalculatorServiceTest.java
```

## Запуск

### Требования

- Java 21+
- Maven 3.8+

> На macOS: `brew install maven`

### Запуск приложения

```bash
git clone https://github.com/AmirOsmanov/test_calculator_java.git
cd test_calculator_java
mvn spring-boot:run
```

### Открыть в браузере

| URL | Описание |
|---|---|
| http://localhost:8080 | Калькулятор (UI) |
| http://localhost:8080/swagger-ui.html | Swagger — документация API |
| http://localhost:8080/actuator/health | Статус приложения |

## API

### POST `/api/v1/calculator/calculate`

Выполняет бинарную операцию над двумя числами.

**Тело запроса:**
```json
{
  "a": 10,
  "b": 2,
  "operation": "DIVIDE"
}
```

**Доступные операции:** `ADD` `SUBTRACT` `MULTIPLY` `DIVIDE` `MODULO` `POWER`

**Ответ:**
```json
{
  "result": 5.0,
  "expression": "10.0 ÷ 2.0 = 5.0"
}
```

---

### GET `/api/v1/calculator/sqrt?value=25`

Вычисляет квадратный корень.

**Ответ:**
```json
{
  "result": 5.0,
  "expression": "√25.0 = 5.0"
}
```

## Тесты

```bash
mvn test
```
