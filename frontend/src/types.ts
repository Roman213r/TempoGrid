export type ProcessStatus = 'ACTIVE' | 'PAUSED' | 'DEGRADED'

export interface ProcessView {
  id: string
  name: string
  priority: number
  status: ProcessStatus
  eventsPerMinute: number
  allocatedCapacity: number
  tempoOk: boolean
  updatedAt: string
}

export interface DashboardResponse {
  productVersion: string
  allocatorOnline: boolean
  totalCapacity: number
  targetThroughputPerMinute: number
  windowSeconds: number
  allocation: Record<string, number>
  processes: ProcessView[]
}