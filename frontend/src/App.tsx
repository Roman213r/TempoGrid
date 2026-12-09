import { useCallback, useEffect, useState } from 'react'
import type { FormEvent } from 'react'
import { createProcess, fetchDashboard, recordEvent } from './api/tempogrid'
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

  return (
    <div className="app">
      <header>
        <h1>TempoGrid</h1>
        <p>Контроль темпу процесів і розподіл ресурсів (React + Spring API + Allocator MS)</p>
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
            <th>Темп (подій/хв)</th>
            <th>Ресурс</th>
            <th>Статус</th>
            <th />
          </tr>
        </thead>
        <tbody>
          {data?.processes.map((p) => (
            <tr key={p.id}>
              <td>{p.name}</td>
              <td>{p.priority}</td>
              <td>{p.eventsPerMinute}</td>
              <td>{p.allocatedCapacity}</td>
              <td className={p.tempoOk ? 'ok' : 'lag'}>
                {p.tempoOk ? 'OK' : 'Відставання'}
              </td>
              <td>
                <button type="button" onClick={() => void onEvent(p.id)}>
                  + подія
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