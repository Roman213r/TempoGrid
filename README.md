# TempoGrid

**TempoGrid** — контроль **темпу бізнес-процесів** і **розподілу ресурсів** у форматі **Fullstack + мікросервіси + Java** (типовий стек для enterprise / МБ на ринку праці).

Репозиторій: [github.com/Roman213r/TempoGrid](https://github.com/Roman213r/TempoGrid)

## Архітектура (v0.2)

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
| `frontend/` | 5173 | React + TypeScript (Vite), dashboard |
| `tempogrid-api/` | 8080 | REST, метрики, темп, оркестрація |
| `tempogrid-allocator/` | 8081 | Мікросервіс розподілу ресурсів |

Кореневий `pom.xml` — **Maven multi-module** parent (`tempogrid-parent`).

## Запуск локально

**1. Allocator** (перший термінал)

```powershell
.\scripts\run-allocator.ps1
```

**2. API** (другий термінал)

```powershell
.\scripts\run-api.ps1
```

**3. Frontend** (третій термінал; для backend спочатку `$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"`)

```powershell
cd frontend
npm install
npm run dev
```

Відкрийте http://localhost:5173 — UI ходить на API через Vite proxy.

Статична панель (legacy): http://localhost:8080/

## Docker (опційно)

```powershell
docker compose up --build
```

Змінна `TEMPOGRID_ALLOCATOR_BASE_URL=http://allocator:8081` для API в compose.

## API

- `GET /api/v1/dashboard` — процеси, темп, allocation
- `POST /api/v1/processes` — `{"name":"...", "priority":1-10}`
- `POST /api/v1/processes/{id}/events` — зафіксувати подію
- Allocator: `POST /api/v1/allocate` — `{ totalCapacity, processes[] }`

Prometheus: http://localhost:8080/actuator/prometheus

## Roadmap

- [x] Мікросервіс `tempogrid-allocator`
- [x] React frontend
- [ ] Kafka + metrics collector
- [ ] Grafana dashboards
- [ ] Kubernetes / HPA

## Ліцензія

Навчальний проєкт для портфоліо.