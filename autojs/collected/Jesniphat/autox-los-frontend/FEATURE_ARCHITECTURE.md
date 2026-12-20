# Feature Architecture Guide

This document defines the architecture and conventions for organizing code within the `src/features` directory.

## Table of Contents

- [Core Principles](#core-principles)
- [Structure Overview](#structure-overview)
- [Smart vs Dumb Components](#smart-vs-dumb-components)
- [Folder Structure Rules](#folder-structure-rules)
- [Type Organization](#type-organization)
- [API Layer Organization](#api-layer-organization)
- [Examples](#examples)
- [Decision Trees](#decision-trees)
- [Migration Guide](#migration-guide)
- [Best Practices](#best-practices)
- [Anti-Patterns](#anti-patterns)
- [FAQ](#faq)

---

## Core Principles

### 1. Smart vs Dumb Component Distinction

Components are categorized into two types:

- **Smart Components**: Components with logic (data fetching, state management, business logic)
- **Dumb Components**: Pure presentational components (props in, JSX out)

### 2. Feature-Level Organization

Each feature is organized around smart components at the root level, with a single `components/` folder for all dumb components.

### 3. Colocation of Related Code

Everything related to a smart component lives together in its folder: UI, logic, hooks, utilities, and types.

### 4. No Entry File

There is **no entry file** (like `DashboardPage.tsx`) at the feature root. The main/root component is treated as a smart component folder.

### 5. Component-Level Types

Each smart component has its own `types.ts` file. Dumb components have inline type definitions.

### 6. Centralized Data Layer

All `useQuery` and `useMutation` hooks are defined in the `api/` folder at the feature level.

### 7. No Barrel Exports

Direct imports from specific files. No `index.ts` files cluttering the structure.

---

## Structure Overview

```
features/[feature-name]/
│
├── [MainSmartComponent]/     # Main/root component (no entry file)
│   ├── [MainSmartComponent].tsx
│   ├── hooks/
│   │   └── use[Main]Controller.ts
│   └── types.ts
│
├── [SmartComponent1]/        # Smart component (has logic)
│   ├── [SmartComponent1].tsx
│   ├── hooks/
│   │   ├── use[Component]Data.ts
│   │   └── use[Component]Controller.ts
│   ├── utils.ts              # Optional: component-specific utilities
│   └── types.ts              # Component-specific types
│
├── [SmartComponent2]/        # Another smart component
│   ├── [SmartComponent2].tsx
│   ├── hooks/
│   └── types.ts
│
├── components/               # Dumb components ONLY
│   ├── [DumbComponent1].tsx  # Inline type definitions
│   ├── [DumbComponent2].tsx  # Inline type definitions
│   └── [DumbComponent3].tsx  # Inline type definitions
│
├── api/                      # Feature-level data layer
│   ├── service.ts            # HTTP calls (API client methods)
│   ├── queries.ts            # ALL useQuery hooks
│   ├── mutations.ts          # ALL useMutation hooks
│   └── types.ts              # API request/response types
│
└── utils/                    # Feature-level utilities (optional)
    ├── formatters.ts
    ├── validators.ts
    └── constants.ts
```

---

## Smart vs Dumb Components

### Smart Components

**Definition**: Components that have any of the following:

- Data fetching (useQuery, useMutation, API calls)
- Complex state management (multiple useState, useReducer)
- Business logic (calculations, validations, transformations)
- Side effects (useEffect with non-trivial logic)

**Location**: Root level of feature folder

**Structure**:
```
SmartComponent/
├── SmartComponent.tsx        # Main component file
├── hooks/                    # Component-specific hooks
│   ├── useComponentData.ts   # Data fetching hooks
│   ├── useComponentLogic.ts  # Business logic hooks
│   └── useComponentController.ts  # Orchestration hook
├── utils.ts                  # Component-specific utilities (optional)
└── types.ts                  # Component-specific types
```

**Example**:
```typescript
// features/dashboard/ActivityList/ActivityList.tsx
'use client'

import { useActivityList } from './hooks/useActivityList'
import { ActivityItem } from '../components/ActivityItem'
import { getItemStyles } from './utils'
import type { ActivityListProps } from './types'

export function ActivityList({ filters }: ActivityListProps) {
  const { activities, isLoading } = useActivityList()

  if (isLoading) return <Skeleton />

  return (
    <div>
      {activities.map(activity => (
        <div key={activity.id} className={getItemStyles(activity.type)}>
          <ActivityItem {...activity} />
        </div>
      ))}
    </div>
  )
}
```

### Dumb Components

**Definition**: Pure presentational components that:

- Only receive props and render JSX
- No data fetching
- No business logic
- May have simple styling logic (conditional CSS classes)
- May have simple local UI state (e.g., `isOpen` for dropdown)

**Location**: `features/[feature-name]/components/` folder

**Structure**: Single file with **inline type definitions**

**Example**:
```typescript
// features/dashboard/components/StatCard.tsx

// ✅ Types defined inline
interface StatCardProps {
  title: string
  value: string
  trend?: string
  icon: React.ComponentType
}

export function StatCard({ title, value, trend, icon: Icon }: StatCardProps) {
  return (
    <div className="card">
      <Icon />
      <h3>{title}</h3>
      <p>{value}</p>
      {trend && <span>{trend}</span>}
    </div>
  )
}
```

---

## Folder Structure Rules

### Rule 1: Smart Component Identification

```
Does component have ANY of these?
├─ Data fetching (useQuery, useMutation, fetch, axios)
├─ Complex state (multiple useState, useReducer)
├─ Business logic (calculations, validations)
├─ Side effects (useEffect with logic)
└─ Component-specific hooks

YES → Create folder at feature root with types.ts
NO  → Single file in components/ with inline types
```

### Rule 2: One `components/` Folder Per Feature

```
features/dashboard/
  components/          ✅ ONLY this one

features/settings/
  components/          ✅ One per feature

// ❌ NEVER nest components/ folders
ActivityList/
  components/          ❌ Don't do this
```

### Rule 3: Flat Smart Components (No Nesting)

All smart components sit at the feature root level, even if they're only used by one parent component.

```
features/dashboard/
├── DashboardContainer/      ✅ Parent smart component
├── ActivityList/            ✅ Child smart component (flat at root)
├── StatsSection/            ✅ Child smart component (flat at root)
└── components/              ✅ All dumb components

// ❌ DON'T nest smart components
DashboardContainer/
  components/
    ActivityList/            ❌ Don't nest smart inside smart
```

### Rule 4: Smart Component Folder Structure

```
SmartComponent/
├── SmartComponent.tsx       # Required: Main component
├── hooks/                   # Required if has logic
│   ├── use[X]Data.ts       # Data fetching (wraps api/ hooks)
│   ├── use[X]Logic.ts      # Business logic
│   └── use[X]Controller.ts # Orchestration (combines multiple concerns)
├── utils.ts                # Optional: Pure utility functions
└── types.ts                # Required: Component-specific types
```

### Rule 5: Dumb Component = Single File with Inline Types

Dumb components are always a single `.tsx` file in the `components/` folder with type definitions inline.

```
components/
├── Header.tsx              ✅ Single file, inline types
├── Card.tsx                ✅ Single file, inline types
└── Badge.tsx               ✅ Single file, inline types

// ❌ NO folders for dumb components
components/
  Header/                   ❌ Don't do this
    Header.tsx
    types.ts
```

### Rule 6: No Entry File at Feature Root

The main component is treated as a smart component folder, not an entry file.

```
// ❌ BAD: Entry file at root
features/dashboard/
  DashboardPage.tsx         ❌ Don't do this
  components/
    ActivityList/

// ✅ GOOD: Main component as smart component folder
features/dashboard/
  DashboardContainer/       ✅ Main component is a smart component folder
    DashboardContainer.tsx
    hooks/
    types.ts
  ActivityList/
  components/
```

### Rule 7: All useQuery/useMutation in api/

All React Query hooks must be defined in the `api/` folder at the feature level.

```
features/dashboard/
├── api/
│   ├── queries.ts          ✅ ALL useQuery hooks here
│   ├── mutations.ts        ✅ ALL useMutation hooks here
│   └── service.ts
└── ActivityList/
    └── hooks/
        └── useActivityList.ts  ✅ Wraps api/ hooks, adds component logic
```

### Rule 8: No index.ts Files

Import directly from specific files. No barrel exports.

```
// ✅ GOOD: Direct imports
import { ActivityList } from './ActivityList/ActivityList'
import type { ActivityListProps } from './ActivityList/types'
import { useDashboardStats } from './api/queries'

// ❌ BAD: Barrel exports
import { ActivityList } from './ActivityList'
import { useDashboardStats } from './api'
```

**Why no index.ts?**
- ✅ Simpler structure - fewer files
- ✅ Explicit imports - clear where things come from
- ✅ No maintenance overhead - no need to update index files
- ✅ Better IDE support - jump to definition goes directly to source
- ✅ Easier debugging - stack traces show actual files

---

## Type Organization

### Smart Component Types

**Location**: `[SmartComponent]/types.ts`

**Content**: All types related to the smart component

```typescript
// features/dashboard/ActivityList/types.ts

// Component props
export interface ActivityListProps {
  filters?: ActivityFilters
  onActivityClick?: (id: string) => void
}

// Domain types specific to this component
export interface Activity {
  id: string
  title: string
  time: string
  type: ActivityType
  icon: React.ReactNode
}

export type ActivityType = 'user' | 'policy' | 'alert' | 'quota'

export interface ActivityFilters {
  type?: ActivityType[]
  dateRange?: DateRange
}

// Hook return types
export interface UseActivityListReturn {
  activities: Activity[]
  isLoading: boolean
  error: Error | null
  refetch: () => void
}

// Internal types (can be non-exported if only used within component)
interface ActivityItemStyle {
  backgroundColor: string
  textColor: string
}
```

**Usage**:
```typescript
// Direct import from types.ts
import type { ActivityListProps, Activity } from './types'
```

### Dumb Component Types

**Location**: Inline in component file

**Content**: Only component props (keep simple)

```typescript
// features/dashboard/components/StatCard.tsx

// ✅ Inline type definition
interface StatCardProps {
  title: string
  value: string
  trend?: string
  trendDirection?: 'up' | 'down'
  icon: React.ComponentType<{ className?: string }>
  gradient?: string
}

export function StatCard({
  title,
  value,
  trend,
  trendDirection,
  icon: Icon,
  gradient = 'bg-gradient-primary',
}: StatCardProps) {
  return (
    <div className="card">
      <Icon className="icon" />
      <h3>{title}</h3>
      <p>{value}</p>
      {trend && (
        <span className={trendDirection === 'up' ? 'text-green' : 'text-red'}>
          {trend}
        </span>
      )}
    </div>
  )
}
```

### API Types

**Location**: `api/types.ts`

**Content**: ONLY API request/response types

```typescript
// features/dashboard/api/types.ts

// Response types
export interface DashboardStatsResponse {
  stats: Array<{
    id: string
    title: string
    value: number
    trend: number
  }>
  totalRequests: number
  timestamp: string
}

export interface ActivityResponse {
  id: string
  title: string
  timestamp: string
  type: string
  metadata: Record<string, unknown>
}

// Request types
export interface GetActivitiesRequest {
  page?: number
  limit?: number
  type?: string[]
}

export interface UpdateDashboardRequest {
  statId: string
  value: number
}
```

### Type Hierarchy

```
features/dashboard/
│
├── ActivityList/
│   └── types.ts              # ActivityList-specific types
│
├── StatsSection/
│   └── types.ts              # StatsSection-specific types
│
├── components/
│   ├── StatCard.tsx          # Inline types
│   └── ActivityItem.tsx      # Inline types
│
└── api/
    └── types.ts              # API request/response types ONLY
```

---

## API Layer Organization

### Structure

```
features/dashboard/api/
├── service.ts            # HTTP client methods (axios/fetch calls)
├── queries.ts            # ALL useQuery hooks
├── mutations.ts          # ALL useMutation hooks
└── types.ts              # API request/response types
```

### service.ts - HTTP Calls

```typescript
// features/dashboard/api/service.ts
import apiClient from '@/services/axios'
import type {
  DashboardStatsResponse,
  ActivityResponse,
  GetActivitiesRequest,
  UpdateDashboardRequest,
} from './types'

export const dashboardApi = {
  // GET requests
  getStats: async (): Promise<DashboardStatsResponse> => {
    const response = await apiClient.get<DashboardStatsResponse>('/dashboard/stats')
    return response.data
  },

  getActivities: async (params: GetActivitiesRequest): Promise<ActivityResponse[]> => {
    const response = await apiClient.get<ActivityResponse[]>('/dashboard/activities', {
      params,
    })
    return response.data
  },

  // POST/PUT/DELETE requests
  updateStats: async (data: UpdateDashboardRequest): Promise<void> => {
    await apiClient.put('/dashboard/stats', data)
  },
}
```

### queries.ts - All useQuery Hooks

```typescript
// features/dashboard/api/queries.ts
import { useQuery } from '@tanstack/react-query'
import { dashboardApi } from './service'
import type { DashboardStatsResponse, ActivityResponse } from './types'

/**
 * Fetch dashboard statistics
 * Auto-refetches every 60 seconds
 */
export function useDashboardStats() {
  return useQuery<DashboardStatsResponse>({
    queryKey: ['dashboard', 'stats'],
    queryFn: dashboardApi.getStats,
    staleTime: 5 * 60 * 1000, // 5 minutes
    refetchInterval: 60 * 1000, // Refetch every 60 seconds
  })
}

/**
 * Fetch dashboard activities
 */
export function useDashboardActivities(page = 1, limit = 10) {
  return useQuery<ActivityResponse[]>({
    queryKey: ['dashboard', 'activities', page, limit],
    queryFn: () => dashboardApi.getActivities({ page, limit }),
    staleTime: 5 * 60 * 1000,
  })
}

/**
 * Fetch dashboard providers
 */
export function useDashboardProviders() {
  return useQuery({
    queryKey: ['dashboard', 'providers'],
    queryFn: dashboardApi.getProviders,
    staleTime: 5 * 60 * 1000,
  })
}
```

### mutations.ts - All useMutation Hooks

```typescript
// features/dashboard/api/mutations.ts
import { useMutation, useQueryClient } from '@tanstack/react-query'
import { dashboardApi } from './service'
import type { UpdateDashboardRequest } from './types'

/**
 * Update dashboard statistics
 * Invalidates stats query on success
 */
export function useUpdateDashboardStats() {
  const queryClient = useQueryClient()

  return useMutation({
    mutationFn: (data: UpdateDashboardRequest) => dashboardApi.updateStats(data),
    onSuccess: () => {
      // Invalidate and refetch stats
      queryClient.invalidateQueries({ queryKey: ['dashboard', 'stats'] })
    },
  })
}
```

### Usage in Smart Components

Smart component hooks wrap API hooks and add component-specific logic:

```typescript
// features/dashboard/ActivityList/hooks/useActivityList.ts
import { useDashboardActivities } from '../../api/queries'
import type { UseActivityListReturn, Activity } from '../types'
import { transformActivity } from '../utils'

/**
 * ActivityList component hook
 * Wraps API hook and adds component-specific logic
 */
export function useActivityList(): UseActivityListReturn {
  const { data, isLoading, error, refetch } = useDashboardActivities()

  // Transform API response to component format
  const activities: Activity[] = data?.map(transformActivity) ?? []

  // Add component-specific logic here
  const filteredActivities = activities.filter(/* ... */)

  return {
    activities: filteredActivities,
    isLoading,
    error,
    refetch,
  }
}
```

**Data Flow**:
```
api/queries.ts (useDashboardActivities)
       ↓ [HTTP call to API]
SmartComponent/hooks/useActivityList.ts
       ↓ [Transform data, add logic]
SmartComponent/Component.tsx
       ↓ [Render UI]
```

---

## Examples

### Example 1: Complete Dashboard Feature

```
features/dashboard/
│
├── DashboardContainer/
│   ├── DashboardContainer.tsx
│   ├── hooks/
│   │   └── useDashboardController.ts
│   └── types.ts
│
├── ActivityList/
│   ├── ActivityList.tsx
│   ├── hooks/
│   │   ├── useActivityList.ts
│   │   └── useActivityFilters.ts
│   ├── utils.ts
│   └── types.ts
│
├── StatsSection/
│   ├── StatsSection.tsx
│   ├── hooks/
│   │   └── useStatsController.ts
│   └── types.ts
│
├── SystemStatus/
│   ├── SystemStatus.tsx
│   ├── hooks/
│   │   └── useSystemStatus.ts
│   └── types.ts
│
├── components/
│   ├── DashboardHeader.tsx
│   ├── StatCard.tsx
│   ├── StatCardSkeleton.tsx
│   ├── ActivityItem.tsx
│   └── SystemStatusBadge.tsx
│
└── api/
    ├── service.ts
    ├── queries.ts
    ├── mutations.ts
    └── types.ts
```

**File Examples**:

```typescript
// features/dashboard/DashboardContainer/DashboardContainer.tsx
'use client'

import { useDashboardController } from './hooks/useDashboardController'
import { ActivityList } from '../ActivityList/ActivityList'
import { StatsSection } from '../StatsSection/StatsSection'
import { SystemStatus } from '../SystemStatus/SystemStatus'
import { DashboardHeader } from '../components/DashboardHeader'
import type { DashboardContainerProps } from './types'

export function DashboardContainer({ initialFilters }: DashboardContainerProps) {
  const { stats, isLoading } = useDashboardController()

  return (
    <div className="bg-[#f8fafc] min-h-screen">
      <main className="p-8">
        <DashboardHeader />
        <StatsSection stats={stats} isLoading={isLoading} />
        <div className="grid grid-cols-1 gap-6 lg:grid-cols-[1.5fr_1fr]">
          <ActivityList filters={initialFilters} />
          <SystemStatus />
        </div>
      </main>
    </div>
  )
}
```

```typescript
// features/dashboard/DashboardContainer/types.ts
export interface DashboardContainerProps {
  initialFilters?: {
    dateRange?: DateRange
  }
}

export interface DashboardState {
  stats: StatCard[]
  isLoading: boolean
  error: Error | null
}
```

```typescript
// features/dashboard/ActivityList/ActivityList.tsx
'use client'

import { useActivityList } from './hooks/useActivityList'
import { ActivityItem } from '../components/ActivityItem'
import { getItemStyles } from './utils'
import type { ActivityListProps } from './types'

export function ActivityList({ filters, onActivityClick }: ActivityListProps) {
  const { activities, isLoading } = useActivityList()

  if (isLoading) return <Skeleton />

  return (
    <div className="card">
      <h3>Recent Activity</h3>
      <div>
        {activities.map(activity => (
          <div
            key={activity.id}
            className={getItemStyles(activity.type)}
            onClick={() => onActivityClick?.(activity.id)}
          >
            <ActivityItem {...activity} />
          </div>
        ))}
      </div>
    </div>
  )
}
```

```typescript
// features/dashboard/ActivityList/types.ts
export interface ActivityListProps {
  filters?: ActivityFilters
  onActivityClick?: (id: string) => void
}

export interface Activity {
  id: string
  title: string
  time: string
  type: ActivityType
  icon: React.ReactNode
}

export type ActivityType = 'user' | 'policy' | 'alert' | 'quota'

export interface ActivityFilters {
  type?: ActivityType[]
  dateRange?: DateRange
}

export interface UseActivityListReturn {
  activities: Activity[]
  isLoading: boolean
  error: Error | null
  refetch: () => void
}
```

```typescript
// features/dashboard/ActivityList/hooks/useActivityList.ts
import { useDashboardActivities } from '../../api/queries'
import type { UseActivityListReturn, Activity } from '../types'
import type { ActivityResponse } from '../../api/types'

export function useActivityList(): UseActivityListReturn {
  const { data, isLoading, error, refetch } = useDashboardActivities()

  // Transform API response to component domain model
  const activities: Activity[] = data?.map(transformToActivity) ?? []

  return { activities, isLoading, error, refetch }
}

function transformToActivity(apiResponse: ActivityResponse): Activity {
  return {
    id: apiResponse.id,
    title: apiResponse.title,
    time: new Date(apiResponse.timestamp).toLocaleString(),
    type: apiResponse.type as ActivityType,
    icon: getIconForType(apiResponse.type),
  }
}
```

```typescript
// features/dashboard/ActivityList/utils.ts
import type { ActivityType } from './types'

export function getItemStyles(type: ActivityType): string {
  switch (type) {
    case 'user':
      return 'bg-[rgba(102,126,234,0.1)] border-blue'
    case 'policy':
      return 'bg-[rgba(16,185,129,0.1)] border-green'
    case 'alert':
      return 'bg-[rgba(239,68,68,0.1)] border-red'
    case 'quota':
      return 'bg-[rgba(245,158,11,0.1)] border-orange'
    default:
      return 'bg-gray-100'
  }
}

export function formatTime(timestamp: string): string {
  return new Date(timestamp).toLocaleString()
}
```

```typescript
// features/dashboard/components/ActivityItem.tsx

// ✅ Inline type
interface ActivityItemProps {
  title: string
  time: string
  icon: React.ReactNode
}

export function ActivityItem({ title, time, icon }: ActivityItemProps) {
  return (
    <div className="flex gap-3 py-3">
      <div className="icon-container">{icon}</div>
      <div className="flex-1">
        <div className="text-sm">{title}</div>
        <div className="text-xs text-gray-500">{time}</div>
      </div>
    </div>
  )
}
```

```typescript
// features/dashboard/components/StatCard.tsx

// ✅ Inline type
interface StatCardProps {
  title: string
  value: string
  trend?: string
  trendDirection?: 'up' | 'down'
  icon: React.ComponentType<{ className?: string }>
  gradient?: string
}

export function StatCard({
  title,
  value,
  trend,
  trendDirection,
  icon: Icon,
  gradient = 'bg-gradient-primary',
}: StatCardProps) {
  return (
    <div className="card">
      <div className="flex items-start justify-between">
        <div className={`icon-wrapper ${gradient}`}>
          <Icon className="h-6 w-6 text-white" />
        </div>
        {trend && (
          <span
            className={`badge ${
              trendDirection === 'up' ? 'bg-green text-green' : 'bg-red text-red'
            }`}
          >
            {trend}
          </span>
        )}
      </div>
      <div className="text-3xl font-bold">{value}</div>
      <div className="text-sm text-gray-600">{title}</div>
    </div>
  )
}
```

```typescript
// features/dashboard/api/service.ts
import apiClient from '@/services/axios'
import type { DashboardStatsResponse, ActivityResponse } from './types'

export const dashboardApi = {
  getStats: async (): Promise<DashboardStatsResponse> => {
    const response = await apiClient.get<DashboardStatsResponse>('/dashboard/stats')
    return response.data
  },

  getActivities: async (): Promise<ActivityResponse[]> => {
    const response = await apiClient.get<ActivityResponse[]>('/dashboard/activities')
    return response.data
  },

  getProviders: async () => {
    const response = await apiClient.get('/dashboard/providers')
    return response.data
  },
}
```

```typescript
// features/dashboard/api/queries.ts
import { useQuery } from '@tanstack/react-query'
import { dashboardApi } from './service'

export function useDashboardStats() {
  return useQuery({
    queryKey: ['dashboard', 'stats'],
    queryFn: dashboardApi.getStats,
    staleTime: 5 * 60 * 1000,
    refetchInterval: 60 * 1000,
  })
}

export function useDashboardActivities() {
  return useQuery({
    queryKey: ['dashboard', 'activities'],
    queryFn: dashboardApi.getActivities,
    staleTime: 5 * 60 * 1000,
  })
}

export function useDashboardProviders() {
  return useQuery({
    queryKey: ['dashboard', 'providers'],
    queryFn: dashboardApi.getProviders,
    staleTime: 5 * 60 * 1000,
  })
}
```

```typescript
// features/dashboard/api/types.ts
export interface DashboardStatsResponse {
  stats: Array<{
    id: string
    title: string
    value: number
    trend: number
  }>
  totalRequests: number
}

export interface ActivityResponse {
  id: string
  title: string
  timestamp: string
  type: string
}
```

**Usage in App Router**:
```typescript
// app/[locale]/dashboard/page.tsx
import { DashboardContainer } from '@/features/dashboard/DashboardContainer/DashboardContainer'

export default function DashboardPage() {
  return <DashboardContainer />
}
```

### Example 2: Settings Feature

```
features/settings/
│
├── SettingsContainer/
│   ├── SettingsContainer.tsx
│   ├── hooks/
│   │   └── useSettingsController.ts
│   └── types.ts
│
├── ProfileTab/
│   ├── ProfileTab.tsx
│   ├── hooks/
│   │   ├── useProfileForm.ts
│   │   └── useProfileUpdate.ts
│   └── types.ts
│
├── SecurityTab/
│   ├── SecurityTab.tsx
│   ├── hooks/
│   │   └── useSecuritySettings.ts
│   └── types.ts
│
├── components/
│   ├── SettingsCard.tsx
│   ├── SettingRow.tsx
│   └── TabNavigation.tsx
│
└── api/
    ├── service.ts
    ├── queries.ts
    ├── mutations.ts
    └── types.ts
```

### Example 3: Simple Login Feature

```
features/login/
│
├── LoginContainer/
│   ├── LoginContainer.tsx
│   ├── hooks/
│   │   └── useLoginController.ts
│   └── types.ts
│
├── components/
│   ├── LoginForm.tsx
│   ├── SignInButton.tsx
│   └── SignOutButton.tsx
│
└── api/
    ├── service.ts
    ├── mutations.ts
    └── types.ts
```

---

## Decision Trees

### Tree 1: Where Does This Component Go?

```
Is the component pure presentation?
│
├─ YES (props in, JSX out, no logic)
│   └─> components/[Component].tsx (with inline types)
│
└─ NO (has data fetching, state, or business logic)
    └─> [Component]/
        ├── [Component].tsx
        ├── hooks/
        └── types.ts
```

### Tree 2: Where Does This Type Go?

```
What kind of type is this?

├─ API Request/Response type?
│   └─> api/types.ts

├─ Smart component type (props, domain, hook returns)?
│   └─> [SmartComponent]/types.ts

├─ Dumb component props?
│   └─> Inline in component file

└─ Shared across MULTIPLE features?
    └─> src/types/
```

### Tree 3: Where Does This Logic Go?

```
Where to put logic?

├─ HTTP call / API client method?
│   └─> api/service.ts

├─ React Query hook (useQuery/useMutation)?
│   └─> api/queries.ts or api/mutations.ts

├─ Component-specific data hook?
│   └─> [SmartComponent]/hooks/use[Component]Data.ts
│       (wraps api/ hook, transforms data)

├─ Component-specific business logic?
│   └─> [SmartComponent]/hooks/use[Component]Logic.ts

├─ Orchestration (combines multiple hooks)?
│   └─> [SmartComponent]/hooks/use[Component]Controller.ts

├─ Pure utility function (no hooks)?
│   └─> [SmartComponent]/utils.ts

└─ Shared across feature?
    └─> features/[feature]/utils/
```

### Tree 4: Smart Component Gets More Complex

```
Component needs sub-components?

├─ Sub-component is DUMB (pure UI)
│   └─> features/[feature]/components/[SubComponent].tsx
│       (with inline types)

└─ Sub-component is SMART (has logic)
    └─> features/[feature]/[SubComponent]/
        ├── [SubComponent].tsx
        ├── hooks/
        └── types.ts
```

### Tree 5: When to Extract to Shared

```
How many components use this?

├─ Used by 1 component in 1 feature
│   └─> Keep in component folder

├─ Used by 2+ components in SAME feature
│   ├─ Dumb? → features/[feature]/components/
│   └─ Smart? → features/[feature]/[Component]/

└─ Used across MULTIPLE features
    ├─ Dumb? → src/components/[Component].tsx
    └─ Smart? → src/components/[Component]/
                ├── [Component].tsx
                ├── hooks/
                └── types.ts
```

---

## Migration Guide

### Step 1: Categorize Components

Review each component and categorize:

```typescript
// ✅ Smart (needs folder + types.ts)
- Has useQuery/useMutation
- Has multiple useState
- Has useEffect with logic
- Has business calculations

// ✅ Dumb (single file + inline types)
- Only renders props
- No data fetching
- No business logic
- Simple conditional rendering
```

### Step 2: Create Folder Structure

```bash
# For feature root smart component (main component):
mkdir -p features/[feature]/[MainComponent]/hooks
touch features/[feature]/[MainComponent]/types.ts

# For each additional smart component:
mkdir -p features/[feature]/[SmartComponent]/hooks
touch features/[feature]/[SmartComponent]/types.ts

# Create components and api folders:
mkdir features/[feature]/components
mkdir -p features/[feature]/api
```

### Step 3: Create API Layer

```bash
cd features/[feature]/api
touch service.ts queries.ts mutations.ts types.ts
```

### Step 4: Remove All index.ts Files

```bash
# Remove all barrel exports
find features/[feature] -name "index.ts" -delete
```

### Step 5: Move Components

```bash
# Move smart components to folders
mkdir features/[feature]/SmartComponent
mv components/SmartComponent.tsx features/[feature]/SmartComponent/

# Move dumb components to components/
mv components/DumbComponent.tsx features/[feature]/components/
```

### Step 6: Extract Logic

For each smart component:

```bash
# Create hooks
touch [SmartComponent]/hooks/use[SmartComponent]Data.ts
touch [SmartComponent]/hooks/use[SmartComponent]Controller.ts

# Create types
touch [SmartComponent]/types.ts

# Move logic from component to hooks
# - Data fetching → use[X]Data.ts
# - Business logic → use[X]Logic.ts
# - Orchestration → use[X]Controller.ts
```

### Step 7: Define API Hooks

Move all `useQuery`/`useMutation` to API layer:

```typescript
// From: features/dashboard/hooks/useDashboardStats.ts
// To: features/dashboard/api/queries.ts

export function useDashboardStats() {
  return useQuery({
    queryKey: ['dashboard', 'stats'],
    queryFn: dashboardApi.getStats,
  })
}
```

### Step 8: Update Imports to Direct Paths

```typescript
// Before (with index.ts)
import { ActivityList } from './ActivityList'
import type { ActivityListProps } from './ActivityList'
import { useActivityList } from './hooks'

// After (direct imports)
import { ActivityList } from './ActivityList/ActivityList'
import type { ActivityListProps } from './ActivityList/types'
import { useActivityList } from './ActivityList/hooks/useActivityList'
```

### Step 9: Update tsconfig.json Path Aliases (Optional)

For cleaner imports, you can use path aliases:

```json
// tsconfig.json
{
  "compilerOptions": {
    "paths": {
      "@/features/*": ["src/features/*"]
    }
  }
}
```

Then import like:
```typescript
import { ActivityList } from '@/features/dashboard/ActivityList/ActivityList'
```

---

## Best Practices

### 1. Start Simple, Extract When Needed

Begin with a component in `components/`. When it needs logic, promote it to a smart component folder.

```bash
# Start
components/ActivityList.tsx

# Needs data fetching? Promote:
mkdir ActivityList/
mv components/ActivityList.tsx ActivityList/
mkdir ActivityList/hooks/
touch ActivityList/types.ts
```

### 2. Keep Components Focused

Each component should have a single responsibility. If a component grows too large (>200 lines), consider splitting it.

### 3. Colocation Over Hierarchy

Keep related code together. A component's hooks, types, and utils should live in its folder.

### 4. Consistent Naming

```typescript
// Component file
ActivityList.tsx

// Component hook
useActivityList.ts

// Component controller
useActivityListController.ts

// Component types
types.ts (not activityListTypes.ts)

// Component utilities
utils.ts (not activityListUtils.ts)
```

### 5. Document Complex Components

Add JSDoc comments to complex smart components:

```typescript
/**
 * ActivityList Component
 *
 * Displays a list of recent activities with filtering and real-time updates.
 *
 * Features:
 * - Auto-refresh every 30 seconds
 * - Filter by activity type
 * - Infinite scroll pagination
 *
 * @example
 * ```tsx
 * <ActivityList
 *   filters={{ type: ['user', 'alert'] }}
 *   onActivityClick={(id) => console.log(id)}
 * />
 * ```
 */
export function ActivityList({ filters, onActivityClick }: ActivityListProps) {
  // ...
}
```

### 6. Use TypeScript Strictly

Define clear prop types for all components:

```typescript
// Smart component - types in types.ts
export interface ActivityListProps {
  filters?: ActivityFilters
  onActivityClick?: (id: string) => void
}

// Dumb component - inline types
interface StatCardProps {
  title: string
  value: string
  trend?: string
}
```

### 7. Direct Imports Are Explicit

Always use direct imports to make it clear where things come from:

```typescript
// ✅ GOOD: Explicit
import { ActivityList } from './ActivityList/ActivityList'
import type { ActivityListProps } from './ActivityList/types'
import { useDashboardStats } from './api/queries'

// You immediately know:
// - ActivityList component lives in ActivityList/ActivityList.tsx
// - Types are in ActivityList/types.ts
// - API hook is in api/queries.ts
```

### 8. Keep Dumb Components Simple

If a dumb component needs more than 3 props or complex logic, consider making it smart:

```typescript
// ⚠️ Getting too complex for dumb component
interface ComplexCardProps {
  data: ComplexData
  onSave: (data: ComplexData) => Promise<void>
  onDelete: () => Promise<void>
  onEdit: () => void
  validationRules: ValidationRule[]
  isEditing: boolean
}

// ✅ Promote to smart component
ComplexCard/
  ComplexCard.tsx
  hooks/
    useComplexCard.ts
  types.ts
```

### 9. One Hook per Concern

Split hooks by concern:

```typescript
// ✅ Good: Separate concerns
hooks/
  useActivityList.ts        // Data fetching
  useActivityFilters.ts     // Filter logic
  useActivityController.ts  // Orchestration

// ❌ Bad: Everything in one hook
hooks/
  useActivityList.ts        // Does everything
```

### 10. Wrap API Hooks in Component Hooks

Don't use API hooks directly in components. Wrap them:

```typescript
// ❌ Bad: Using API hook directly in component
export function ActivityList() {
  const { data } = useDashboardActivities()  // API hook
  // ...
}

// ✅ Good: Wrap API hook in component hook
export function ActivityList() {
  const { activities } = useActivityList()  // Component hook
  // ...
}

// ActivityList/hooks/useActivityList.ts
export function useActivityList() {
  const { data } = useDashboardActivities()  // API hook

  // Transform and add logic
  const activities = data?.map(transform)

  return { activities }
}
```

---

## Anti-Patterns

### ❌ Using index.ts Barrel Exports

```
// ❌ BAD
ActivityList/
  ActivityList.tsx
  types.ts
  index.ts              # Don't create this

// ✅ GOOD
ActivityList/
  ActivityList.tsx
  types.ts              # No index.ts
```

### ❌ Nesting Smart Components

```
// ❌ BAD
StatsSection/
  components/
    StatCard/              # Smart component nested
      StatCard.tsx
      hooks/

// ✅ GOOD
StatsSection/              # Smart component
StatCard/                  # Smart component (flat at root)
```

### ❌ Creating Folders for Dumb Components

```
// ❌ BAD
components/
  Header/
    Header.tsx
    types.ts

// ✅ GOOD
components/
  Header.tsx             # Inline types
```

### ❌ Separate types.ts for Dumb Components

```
// ❌ BAD
components/
  StatCard.tsx
  types.ts               # Separate types file

// ✅ GOOD
components/
  StatCard.tsx           # Inline types
```

### ❌ Mixing Smart and Dumb in Same Folder

```
// ❌ BAD
components/
  Header.tsx             # Dumb
  ActivityList.tsx       # Smart (has hooks!)
  Card.tsx              # Dumb

// ✅ GOOD
ActivityList/            # Smart (has folder)
  ActivityList.tsx
  hooks/
  types.ts
components/
  Header.tsx            # Dumb
  Card.tsx              # Dumb
```

### ❌ Multiple components/ Folders

```
// ❌ BAD
features/dashboard/
  components/
  ActivityList/
    components/          # ❌ Nested components folder

// ✅ GOOD
features/dashboard/
  components/            # ✅ Only one
  ActivityList/
```

### ❌ Creating Entry File at Feature Root

```
// ❌ BAD
features/dashboard/
  DashboardPage.tsx      # Entry file
  components/
    ActivityList/

// ✅ GOOD
features/dashboard/
  DashboardContainer/    # Main component as smart component
    DashboardContainer.tsx
    hooks/
    types.ts
  ActivityList/
  components/
```

### ❌ useQuery/useMutation Outside api/

```
// ❌ BAD
ActivityList/hooks/useActivityList.ts:
  return useQuery({...})   # Direct useQuery in component hook

// ✅ GOOD
api/queries.ts:
  export function useDashboardActivities() {
    return useQuery({...})
  }

ActivityList/hooks/useActivityList.ts:
  const { data } = useDashboardActivities()  # Wraps API hook
  return { activities: transformData(data) }
```

### ❌ API Types Mixed with Component Types

```
// ❌ BAD
ActivityList/types.ts:
  export interface ActivityListProps {...}     # Component
  export interface ActivityResponse {...}      # API - wrong place!

// ✅ GOOD
ActivityList/types.ts:
  export interface ActivityListProps {...}     # Component types

api/types.ts:
  export interface ActivityResponse {...}      # API types
```

### ❌ Importing from index.ts

```
// ❌ BAD
import { ActivityList } from './ActivityList'
import { useDashboardStats } from './api'

// ✅ GOOD
import { ActivityList } from './ActivityList/ActivityList'
import { useDashboardStats } from './api/queries'
```

---

## FAQ

### Q: Why no index.ts files?

**A**:
- ✅ Simpler structure - fewer files to maintain
- ✅ Explicit imports - immediately clear where code comes from
- ✅ Better IDE support - "Go to definition" goes directly to source file
- ✅ Easier debugging - stack traces show actual file paths
- ✅ No maintenance overhead - no need to remember to update index files
- ✅ Prevents circular dependencies - no accidental re-exports

### Q: Won't imports be verbose?

**A**: Slightly, but the explicitness is worth it:

```typescript
// With index.ts (implicit)
import { ActivityList } from './ActivityList'

// Without index.ts (explicit)
import { ActivityList } from './ActivityList/ActivityList'
```

The extra `/ActivityList` makes it crystal clear where the component lives. You can also use path aliases in `tsconfig.json` to reduce verbosity.

### Q: What if a dumb component is only used by one smart component?

**A**: It still goes in `components/` folder with inline types. Even if only one component uses it now, it might be shared later, and keeping it in `components/` maintains consistency.

### Q: Can a smart component import another smart component?

**A**: Yes! Smart components can import other smart components at the same level:

```typescript
// features/dashboard/DashboardContainer/DashboardContainer.tsx
import { ActivityList } from '../ActivityList/ActivityList'
import { StatsSection } from '../StatsSection/StatsSection'
```

### Q: Should I always create types.ts for smart components?

**A**: Yes. Even if you only have props, create `types.ts` for consistency and future growth:

```typescript
// SmartComponent/types.ts
export interface SmartComponentProps {
  id: string
}

// Even if minimal, create the file
```

### Q: Can I use useQuery directly in a component hook?

**A**: No. All `useQuery`/`useMutation` must be defined in `api/queries.ts` or `api/mutations.ts`. Component hooks should wrap API hooks:

```typescript
// ❌ BAD
// ActivityList/hooks/useActivityList.ts
export function useActivityList() {
  return useQuery({...})  // Direct useQuery
}

// ✅ GOOD
// api/queries.ts
export function useDashboardActivities() {
  return useQuery({...})
}

// ActivityList/hooks/useActivityList.ts
export function useActivityList() {
  const { data } = useDashboardActivities()  // Wraps API hook
  return { activities: transform(data) }
}
```

### Q: What about shared hooks across features?

**A**: Put them in `src/hooks/`:

```
src/hooks/
  useDebounce.ts         # Shared across features
  useLocalStorage.ts     # Shared across features

features/dashboard/
  ActivityList/
    hooks/
      useActivityList.ts # Dashboard-specific
```

### Q: When should I create utils.ts for a smart component?

**A**: Create `utils.ts` when you have pure utility functions (no hooks) specific to that component:

```typescript
// ActivityList/utils.ts
export function getItemStyles(type: string): string {...}
export function formatTime(timestamp: string): string {...}
export function sortActivities(activities: Activity[]): Activity[] {...}
```

### Q: How do I handle shared types between smart and dumb components?

**A**: Export types from smart component's `types.ts` and import in dumb components:

```typescript
// ActivityList/types.ts
export type ActivityType = 'user' | 'policy' | 'alert'

// components/ActivityItem.tsx
import type { ActivityType } from '../ActivityList/types'

interface ActivityItemProps {
  type: ActivityType
  // ...
}
```

### Q: Should API types match component types exactly?

**A**: No! Transform API types to component domain types:

```typescript
// api/types.ts - API response
export interface ActivityResponse {
  id: string
  title: string
  timestamp: string      // ISO string from API
  type: string
}

// ActivityList/types.ts - Component domain
export interface Activity {
  id: string
  title: string
  time: string           // Formatted for display
  type: ActivityType     // Stricter type
  icon: React.ReactNode  // Added for UI
}

// Transform in hook
export function useActivityList() {
  const { data } = useDashboardActivities()  // ActivityResponse[]

  const activities: Activity[] = data?.map(response => ({
    id: response.id,
    title: response.title,
    time: new Date(response.timestamp).toLocaleString(),
    type: response.type as ActivityType,
    icon: getIconForType(response.type),
  })) ?? []

  return { activities }
}
```

---

## Summary

### Key Principles

1. **Smart components** (with logic) get their own folder with `types.ts` at feature root
2. **Dumb components** (pure UI) are single files in `components/` with inline types
3. **One `components/` folder per feature** - no nesting
4. **Flat structure** - all smart components at same level
5. **No entry file** - main component is a smart component folder
6. **Component-level types** - each smart component has `types.ts`
7. **Inline types for dumb components** - keep it simple
8. **All useQuery/useMutation in api/** - centralized data layer
9. **No index.ts files** - direct, explicit imports
10. **Colocation** - keep related code together
11. **Controller = Hook** - orchestration logic goes in hooks/ folder

### File Structure Pattern

```
features/[feature]/
├── [MainSmartComponent]/      # No entry file, main is smart component
│   ├── [MainSmartComponent].tsx
│   ├── hooks/
│   └── types.ts
├── [SmartComponent1]/         # Additional smart components
│   ├── [SmartComponent1].tsx
│   ├── hooks/
│   └── types.ts
├── components/                # Single dumb components folder
│   ├── DumbComponent1.tsx    # Inline types
│   └── DumbComponent2.tsx    # Inline types
└── api/                       # Centralized data layer
    ├── service.ts            # HTTP calls
    ├── queries.ts            # ALL useQuery hooks
    ├── mutations.ts          # ALL useMutation hooks
    └── types.ts              # API request/response types
```

### Import Pattern

```typescript
// Direct, explicit imports (no index.ts)
import { ActivityList } from './ActivityList/ActivityList'
import type { ActivityListProps } from './ActivityList/types'
import { useDashboardStats } from './api/queries'
import { DashboardHeader } from './components/DashboardHeader'
```

### Type Organization

```
SmartComponent/types.ts        # Component-specific types
components/Component.tsx       # Inline types
api/types.ts                   # API types only
```

### Data Flow

```
api/service.ts
     ↓ [HTTP call]
api/queries.ts (useDashboardStats)
     ↓ [React Query]
SmartComponent/hooks/useComponentData.ts
     ↓ [Transform + component logic]
SmartComponent/Component.tsx
     ↓ [Render]
components/DumbComponent.tsx (receives props)
```

This architecture provides clear conventions, explicit imports, reduces decision fatigue, and scales from small to large features while maintaining consistency and true component encapsulation without the overhead of barrel exports.
