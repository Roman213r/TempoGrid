# TempoGrid

**TempoGrid** — сервіс контролю **темпу виконання бізнес-процесів** і **розподілу обмежених ресурсів** (worker capacity, thread pool, CPU share) у високонавантажених системах. Підходить як навчальний і демо-проєкт під стек **Fullstack + мікросервіси + Java**, який часто зустрічається на ринку праці в Україні та ЄС.

## Чому Java (а не лише Python/Go)?

| Критерій | Java + Spring Boot |
|----------|---------------------|
| Ринок праці | Вакансії **Java Fullstack**, **мікросервіси**, банки, e-commerce, enterprise |
| Метрики та навантаження | Spring Actuator, **Micrometer**, Prometheus, Grafana — стандарт індустрії |
| Бізнес-процеси | Інтеграція з Camunda, Kafka, JPA; зріла екосистема |
| Алгоритми розподілу | Прозора реалізація на JVM, легко покрити unit-тестами |
| Подальший Fullstack | REST API (Java) + React/Angular/Vue (окремий модуль у портфоліо) |

**Go** — чудовий для низькорівневого throughput, але частіше DevOps/backend SRE. **Python** — data/ML та скрипти, рідше core high-load BPMS у великих компаніях. Для цілей **МБ + метрики + кар’єра** — **Java 17 + Spring Boot 3** — збалансований вибір.

## Архітектура (MVP)

```text
[ UI static/index.html ] --> REST /api/v1/*
                                    |
                    +---------------+---------------+
                    |                               |
            ProcessRegistry                  TempoTracker
            (бізнес-процеси)                 (скользяче вікно)
                    |
            WeightedResourceAllocator
            (пріоритетний розподіл пулу)
                    |
            Micrometer / Prometheus
```

### Алгоритм розподілу ресурсів

Активні процеси отримують частку пулу пропорційно **пріоритету (вазі)**:

\[
\text{share}_i = \text{capacity} \times \frac{w_i}{\sum w_j}
\]

Процеси в статусі `PAUSED` не беруть участі — емуляція throttling під навантаженням.

### Контроль темпу

Для кожного процесу рахується кількість подій за вікно (`tempogrid.tempo.window-seconds`) і переводиться в **подій/хв**. Якщо темп нижче 80% від цілі — статус **«Відставання»** (можна розширити до алертів у Prometheus).

## Модулі (Maven / Spring)

| Залежність | Призначення |
|------------|-------------|
| `spring-boot-starter-web` | REST API |
| `spring-boot-starter-validation` | Валідація DTO |
| `spring-boot-starter-actuator` | Health, metrics endpoints |
| `micrometer-registry-prometheus` | Експорт метрик для Prometheus |

Конфігурація: `src/main/resources/application.yml`.

## Вимоги

- **JDK 17+** (у вас встановлено Java 17)
- Maven (у проєкті є **Maven Wrapper** — окремо ставити не обов’язково)

## Встановлення та запуск

```powershell
cd "C:\Users\ibabi\OneDrive\Рабочий стол\TempoGrid"
.\mvnw.cmd clean test
.\mvnw.cmd spring-boot:run
```

Відкрийте:

- Панель: http://localhost:8080/
- Dashboard API: http://localhost:8080/api/v1/dashboard
- Prometheus: http://localhost:8080/actuator/prometheus
- Health: http://localhost:8080/actuator/health

## Приклад API

```http
POST /api/v1/processes
Content-Type: application/json

{"name": "Платіжний шлюз", "priority": 10}
```

```http
POST /api/v1/processes/{id}/events
```

## Roadmap (мікросервіси для портфоліо)

1. **tempogrid-api** (цей репозиторій) — orchestration + REST  
2. **tempogrid-metrics-collector** — Kafka + агрегація подій  
3. **tempogrid-allocator** — окремий сервіс з policy engine  
4. **Frontend** — React + TypeScript, графіки з Prometheus/Grafana embed  
5. **K8s** — HPA на основі `tempogrid.process.tempo_epm`

## Ліцензія

Навчальний проєкт — використовуйте вільно у портфоліо.