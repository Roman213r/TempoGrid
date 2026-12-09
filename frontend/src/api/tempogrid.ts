import type { DashboardResponse, ProcessStatus } from '../types'

const API = import.meta.env.VITE_API_URL ?? ''

export async function fetchDashboard(): Promise<DashboardResponse> {
  const res = await fetch(`${API}/api/v1/dashboard`)
  if (!res.ok) {
    throw new Error(`Dashboard: ${res.status}`)
  }
  return res.json() as Promise<DashboardResponse>
}

export async function createProcess(name: string, priority: number): Promise<void> {
  const res = await fetch(`${API}/api/v1/processes`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ name, priority }),
  })
  if (!res.ok) {
    const body = (await res.json().catch(() => ({}))) as { error?: string }
    throw new Error(body.error ?? `Create: ${res.status}`)
  }
}

export async function recordEvent(processId: string): Promise<void> {
  const res = await fetch(`${API}/api/v1/processes/${processId}/events`, { method: 'POST' })
  if (!res.ok) {
    throw new Error(`Event: ${res.status}`)
  }
}

export async function setProcessStatus(processId: string, status: ProcessStatus): Promise<void> {
  const res = await fetch(`${API}/api/v1/processes/${processId}/status`, {
    method: 'PATCH',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ status }),
  })
  if (!res.ok) {
    const body = (await res.json().catch(() => ({}))) as { error?: string }
    throw new Error(body.error ?? `Status: ${res.status}`)
  }
}