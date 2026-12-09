# Changelog

Формат на основі [Keep a Changelog](https://keepachangelog.com/). Версіонування: [SemVer](https://semver.org/).

## [0.2.0] - 2025-12-09

### Added
- Maven multi-module: `tempogrid-api`, `tempogrid-allocator`
- Мікросервіс allocator (`POST /api/v1/allocate`)
- React + TypeScript dashboard (Vite)
- Пауза / відновлення бізнес-процесу (`PATCH /api/v1/processes/{id}/status`)
- Версія продукту в API та UI (`productVersion`, `allocatorOnline`)
- Docker Compose, скрипти запуску PowerShell
- Prometheus metrics (API)

### Changed
- Розподіл ресурсів винесено в окремий сервіс

## [0.1.0] - 2025-12-07

### Added
- Початковий Spring Boot MVP: процеси, темп, weighted allocation в моноліті

[0.2.0]: https://github.com/Roman213r/TempoGrid/releases/tag/v0.2.0
[0.1.0]: https://github.com/Roman213r/TempoGrid/releases/tag/v0.1.0