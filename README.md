# TempoGrid

**Java microservices platform for business-process tempo control, weighted resource allocation, React dashboard, and Prometheus metrics.**

Контроль темпу бізнес-процесів і розподіл обмежених ресурсів (Fullstack + мікросервіси). Версія продукту: **0.2.0** — див. [Releases](https://github.com/Roman213r/TempoGrid/releases) та [CHANGELOG.md](CHANGELOG.md).

## Technologies

`java` · `spring-boot` · `microservices` · `react` · `typescript` · `vite` · `docker` · `prometheus` · `micrometer` · `maven` · `rest-api` · `fullstack` · `backend`

## Архітектура

```text
[ React :5173 ] ----proxy /api----> [ tempogrid-api :8080 ]
         |                              |
         |                    ProcessRegistry, TempoTracker
         |                              |
         |                    RestClient POST /allocate
         v                              v
                            [ tempogrid-allocator :8081 ]
                            WeightedResourceAllocator
```

| Модуль | Порт | Роль |
|--------|------|------|
| `frontend/` | 5173 | React + TypeScript (Vite) |
| `tempogrid-api/` | 8080 | REST, метрики, темп |
| `tempogrid-allocator/` | 8081 | Розподіл ресурсів за пріоритетом |

## Запуск

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
.\scripts\run-allocator.ps1   # термінал 1
.\scripts\run-api.ps1         # термінал 2
cd frontend; npm install; npm run dev   # термінал 3
```

- UI: http://localhost:5173  
- Prometheus: http://localhost:8080/actuator/prometheus  

## API (v0.2)

| Метод | Шлях | Опис |
|-------|------|------|
| GET | `/api/v1/dashboard` | Версія, статус allocator, процеси |
| POST | `/api/v1/processes` | Новий процес |
| POST | `/api/v1/processes/{id}/events` | Подія (темп) |
| PATCH | `/api/v1/processes/{id}/status` | `ACTIVE` / `PAUSED` / `DEGRADED` |
| POST | `/api/v1/allocate` | Allocator MS |

## Версіонування

- SemVer у файлі [VERSION](VERSION)
- Історія змін: [CHANGELOG.md](CHANGELOG.md)
- Git-теги та GitHub Releases: `v0.1.0`, `v0.2.0`

## Ліцензія

Навчальний проєкт для портфоліо.