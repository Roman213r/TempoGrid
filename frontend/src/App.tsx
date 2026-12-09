import { useCallback, useEffect, useState } from 'react'
import type { FormEvent } from 'react'
import { createProcess, fetchDashboard, recordEvent, setProcessStatus } from './api/tempogrid'
import type { DashboardResponse } from './types'
import './App.css'

function App() {
  const [data, setData] = useState<DashboardResponse | null>(null)
  const [error, setError] = useState<string | null>(null)
  const [name, setName] = useState('')
  const [priority, setPriority] = useState(5)
  const [loading, setLoading] = useState(false)

  const load = useCallback(async () => {
    try {
      setError(null)
      const dashboard = await fetchDashboard()
      setData(dashboard)
    } catch (e) {
      setError(e instanceof Error ? e.message : 'Помилка завантаження')
    }
  }, [])

  useEffect(() => {
    void load()
    const id = window.setInterval(() => void load(), 5000)
    return () => window.clearInterval(id)
  }, [load])

  async function onCreate(e: FormEvent) {
    e.preventDefault()
    if (!name.trim()) return
    setLoading(true)
    try {
      await createProcess(name.trim(), priority)
      setName('')
      await load()
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Помилка створення')
    } finally {
      setLoading(false)
    }
  }

  async function onEvent(id: string) {
    try {
      await recordEvent(id)
      await load()
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Помилка події')
    }
  }

  async function onTogglePause(id: string, status: string) {
    try {
      const next = status === 'ACTIVE' ? 'PAUSED' : 'ACTIVE'
      await setProcessStatus(id, next)
      await load()
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Помилка статусу')
    }
  }

  const capacity = data?.totalCapacity ?? 100

  return (
    <div className="app">
      <header>
        <div className="header-row">
          <h1>TempoGrid</h1>
          {data && <span className="version">v{data.productVersion}</span>}
        </div>
        <p>Контроль темпу процесів і розподіл ресурсів</p>
        {data && (
          <p className={`allocator ${data.allocatorOnline ? 'up' : 'down'}`}>
            Allocator: {data.allocatorOnline ? 'online' : 'offline'}
          </p>
        )}
      </header>

      {error && <p className="error">{error}</p>}

      {data && (
        <p className="meta">
          Пул: <strong>{data.totalCapacity}</strong> · Ціль:{' '}
          <strong>{data.targetThroughputPerMinute}</strong> подій/хв · Вікно:{' '}
          <strong>{data.windowSeconds}</strong> с
        </p>
      )}

      <form className="create" onSubmit={onCreate}>
        <input
          placeholder="Назва процесу"
          value={name}
          onChange={(e) => setName(e.target.value)}
        />
        <input
          type="number"
          min={1}
          max={10}
          value={priority}
          onChange={(e) => setPriority(Number(e.target.value))}
          title="Пріоритет 1–10"
        />
        <button type="submit" disabled={loading}>
          Додати процес
        </button>
      </form>

      <table>
        <thead>
          <tr>
            <th>Процес</th>
            <th>Пріоритет</th>
            <th>Темп</th>
            <th>Ресурс</th>
            <th>Частка пулу</th>
            <th>Темп / стан</th>
            <th>Дії</th>
          </tr>
        </thead>
        <tbody>
          {data?.processes.map((p) => (
            <tr key={p.id} className={p.status !== 'ACTIVE' ? 'paused' : ''}>
              <td>{p.name}</td>
              <td>{p.priority}</td>
              <td>{p.eventsPerMinute}</td>
              <td>{p.allocatedCapacity}</td>
              <td>
                <div className="bar-track">
                  <div
                    className="bar-fill"
                    style={{ width: `${Math.min(100, (p.allocatedCapacity / capacity) * 100)}%` }}
                  />
                </div>
              </td>
              <td className={p.tempoOk ? 'ok' : 'lag'}>
                {p.status} · {p.tempoOk ? 'OK' : 'Відставання'}
              </td>
              <td className="actions">
                <button type="button" onClick={() => void onEvent(p.id)} disabled={p.status !== 'ACTIVE'}>
                  + подія
                </button>
                <button type="button" onClick={() => void onTogglePause(p.id, p.status)}>
                  {p.status === 'ACTIVE' ? 'Пауза' : 'Увімкнути'}
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}

export default App