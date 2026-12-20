# คู่มือสถาปัตยกรรม Feature

เอกสารนี้อธิบายสถาปัตยกรรมและกติกาในการจัดระเบียบโค้ดภายในไดเรกทอรี `src/features`

## สารบัญ

- [หลักการสำคัญ](#หลักการสำคัญ)
- [ภาพรวมโครงสร้าง](#ภาพรวมโครงสร้าง)
- [Smart vs Dumb Components](#smart-vs-dumb-components)
- [กฎโครงสร้างโฟลเดอร์](#กฎโครงสร้างโฟลเดอร์)
- [การจัดระเบียบ Types](#การจัดระเบียบ-types)
- [การจัดระเบียบ API Layer](#การจัดระเบียบ-api-layer)
- [ตัวอย่าง](#ตัวอย่าง)
- [Decision Trees](#decision-trees)
- [คู่มือ Migration](#คู่มือ-migration)
- [แนวทางปฏิบัติที่ดี](#แนวทางปฏิบัติที่ดี)
- [Anti-Patterns](#anti-patterns)
- [FAQ](#faq)

---

## หลักการสำคัญ

### 1. การแยก Smart vs Dumb Component

คอมโพเนนต์ถูกแบ่งออกเป็น 2 ประเภท:

- **Smart Components**: คอมโพเนนต์ที่มี logic (ดึงข้อมูล, จัดการ state, business logic)
- **Dumb Components**: คอมโพเนนต์แสดงผลล้วนๆ (รับ props เข้า, คืน JSX ออก)

### 2. การจัดระเบียบในระดับ Feature

แต่ละ feature จะถูกจัดรอบๆ smart components ที่ระดับ root โดยมีโฟลเดอร์ `components/` เพียงอันเดียวสำหรับ dumb components ทั้งหมด

### 3. การวางโค้ดที่เกี่ยวข้องไว้ด้วยกัน (Colocation)

ทุกอย่างที่เกี่ยวข้องกับ smart component จะอยู่รวมกันในโฟลเดอร์ของมัน: UI, logic, hooks, utilities และ types

### 4. ไม่มี Entry File

ที่ root ของ feature จะ **ไม่มี entry file** (เช่น `DashboardPage.tsx`) คอมโพเนนต์หลัก/คอมโพเนนต์ root จะถูกมองว่าเป็นโฟลเดอร์ smart component หนึ่งตัว

### 5. Types ระดับ Component

smart component แต่ละตัวจะมีไฟล์ `types.ts` เป็นของตัวเอง ส่วน dumb components จะใช้ type แบบ inline ในไฟล์คอมโพเนนต์

### 6. Data Layer รวมศูนย์

ทุก `useQuery` และ `useMutation` hooks จะถูกประกาศในโฟลเดอร์ `api/` ระดับ feature

### 7. ไม่มี Barrel Exports

ใช้การ import ตรงจากไฟล์เฉพาะ ไม่มีไฟล์ `index.ts` ที่ทำให้โครงสร้างรก

---

## ภาพรวมโครงสร้าง

```text
features/[feature-name]/
│
├── [MainSmartComponent]/     # คอมโพเนนต์หลัก/root (ไม่มี entry file)
│   ├── [MainSmartComponent].tsx
│   ├── hooks/
│   │   └── use[Main]Controller.ts
│   └── types.ts
│
├── [SmartComponent1]/        # Smart component (มี logic)
│   ├── [SmartComponent1].tsx
│   ├── hooks/
│   │   ├── use[Component]Data.ts
│   │   └── use[Component]Controller.ts
│   ├── utils.ts              # ตัวเลือก: utilities เฉพาะ component
│   └── types.ts              # Types เฉพาะ component
│
├── [SmartComponent2]/        # Smart component อีกตัว
│   ├── [SmartComponent2].tsx
│   ├── hooks/
│   └── types.ts
│
├── components/               # เฉพาะ Dumb components เท่านั้น
│   ├── [DumbComponent1].tsx  # Inline type definitions
│   ├── [DumbComponent2].tsx  # Inline type definitions
│   └── [DumbComponent3].tsx  # Inline type definitions
│
├── api/                      # Data layer ระดับ feature
│   ├── service.ts            # HTTP calls (API client methods)
│   ├── queries.ts            # useQuery hooks ทั้งหมด
│   ├── mutations.ts          # useMutation hooks ทั้งหมด
│   └── types.ts              # API request/response types
│
└── utils/                    # Utilities ระดับ feature (ตัวเลือก)
		├── formatters.ts
		├── validators.ts
		└── constants.ts
```

---

## Smart vs Dumb Components

### Smart Components

**คำจำกัดความ**: คอมโพเนนต์ที่มีสิ่งใดสิ่งหนึ่งต่อไปนี้:

- ดึงข้อมูล (useQuery, useMutation, API calls)
- จัดการ state ซับซ้อน (หลาย useState, useReducer)
- มี business logic (การคำนวณ, validation, การแปลงข้อมูล)
- มี side effects (useEffect ที่มี logic ไม่ธรรมดา)

**ตำแหน่ง**: อยู่ที่ระดับ root ของโฟลเดอร์ feature

**โครงสร้าง**:

```text
SmartComponent/
├── SmartComponent.tsx        # ไฟล์คอมโพเนนต์หลัก
├── hooks/                    # Hooks เฉพาะ component
│   ├── useComponentData.ts   # Hooks ดึงข้อมูล
│   ├── useComponentLogic.ts  # Hooks ทำ business logic
│   └── useComponentController.ts  # Hook ประสานงาน
├── utils.ts                  # Utilities เฉพาะ component (ตัวเลือก)
└── types.ts                  # Types เฉพาะ component
```

**ตัวอย่าง**:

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

**คำจำกัดความ**: คอมโพเนนต์แสดงผลล้วนๆ ที่:

- รับ props แล้ว render JSX เท่านั้น
- ไม่มีการดึงข้อมูล
- ไม่มี business logic
- อาจมี styling logic ง่ายๆ (เช่น className แบบมีเงื่อนไข)
- อาจมี local UI state ง่ายๆ (เช่น `isOpen` สำหรับ dropdown)

**ตำแหน่ง**: อยู่ในโฟลเดอร์ `features/[feature-name]/components/`

**โครงสร้าง**: ไฟล์เดียว พร้อม **inline type definitions**

**ตัวอย่าง**:

```typescript
// features/dashboard/components/StatCard.tsx

// ✅ กำหนด types แบบ inline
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

## กฎโครงสร้างโฟลเดอร์

### กฎที่ 1: การระบุ Smart Component

```text
คอมโพเนนต์มีอย่างน้อยหนึ่งอย่างต่อไปนี้หรือไม่?
├─ ดึงข้อมูล (useQuery, useMutation, fetch, axios)
├─ จัดการ state ซับซ้อน (หลาย useState, useReducer)
├─ มี business logic (การคำนวณ, validation)
├─ มี side effects (useEffect ที่มี logic)
└─ มี hooks เฉพาะ component

ถ้า “มี” → สร้างโฟลเดอร์ที่ feature root และมี types.ts
ถ้า “ไม่มี” → เป็นไฟล์เดียวใน components/ พร้อม inline types
```

### กฎที่ 2: มีโฟลเดอร์ `components/` เพียงอันเดียวต่อ Feature

```text
features/dashboard/
	components/          ✅ มีแค่อันนี้อันเดียว

features/settings/
	components/          ✅ หนึ่งอันต่อหนึ่ง feature

// ❌ ห้ามซ้อนโฟลเดอร์ components/
ActivityList/
	components/          ❌ ห้ามทำแบบนี้
```

### กฎที่ 3: Smart Components ต้อง Flat (ไม่ซ้อนโฟลเดอร์)

smart components ทั้งหมดอยู่ที่ feature root แม้จะถูกใช้โดย parent component เพียงตัวเดียวก็ตาม

```text
features/dashboard/
├── DashboardContainer/      ✅ Smart component แม่
├── ActivityList/            ✅ Smart component ลูก (อยู่ root)
├── StatsSection/            ✅ Smart component ลูก (อยู่ root)
└── components/              ✅ Dumb components ทั้งหมด

// ❌ ห้ามซ้อน smart components
DashboardContainer/
	components/
		ActivityList/            ❌ ห้ามซ้อน smart ไว้ใน smart
```

### กฎที่ 4: โครงสร้างโฟลเดอร์ของ Smart Component

```text
SmartComponent/
├── SmartComponent.tsx       # จำเป็น: คอมโพเนนต์หลัก
├── hooks/                   # จำเป็นถ้ามี logic
│   ├── use[X]Data.ts       # ดึงข้อมูล (wrap api/ hooks)
│   ├── use[X]Logic.ts      # Business logic
│   └── use[X]Controller.ts # Orchestration (รวมหลาย concern)
├── utils.ts                # ตัวเลือก: Pure utilities
└── types.ts                # จำเป็น: Types เฉพาะ component
```

### กฎที่ 5: Dumb Component = ไฟล์เดียว + Inline Types

Dumb components เป็นไฟล์ `.tsx` เดียวในโฟลเดอร์ `components/` พร้อม type แบบ inline เสมอ

```text
components/
├── Header.tsx              ✅ ไฟล์เดียว, inline types
├── Card.tsx                ✅ ไฟล์เดียว, inline types
└── Badge.tsx               ✅ ไฟล์เดียว, inline types

// ❌ ห้ามสร้างโฟลเดอร์สำหรับ dumb component
components/
	Header/                   ❌ ห้ามทำแบบนี้
		Header.tsx
		types.ts
```

### กฎที่ 6: ไม่มี Entry File ที่ Feature Root

คอมโพเนนต์หลักจะถูกจัดเป็นโฟลเดอร์ smart component ไม่ใช่ไฟล์ entry เดี่ยวๆ

```text
// ❌ ไม่ดี: มี entry file ที่ root
features/dashboard/
	DashboardPage.tsx         ❌ ห้ามทำแบบนี้
	components/
		ActivityList/

// ✅ ดี: คอมโพเนนต์หลักเป็นโฟลเดอร์ smart component
features/dashboard/
	DashboardContainer/       ✅ คอมโพเนนต์หลักเป็น smart component
		DashboardContainer.tsx
		hooks/
		types.ts
	ActivityList/
	components/
```

### กฎที่ 7: useQuery/useMutation ทั้งหมดต้องอยู่ใน api/

React Query hooks ทั้งหมดต้องถูกประกาศในโฟลเดอร์ `api/` ระดับ feature

```text
features/dashboard/
├── api/
│   ├── queries.ts          ✅ useQuery hooks ทั้งหมดอยู่ที่นี่
│   ├── mutations.ts        ✅ useMutation hooks ทั้งหมดอยู่ที่นี่
│   └── service.ts
└── ActivityList/
		└── hooks/
				└── useActivityList.ts  ✅ wrap api/ hooks และเพิ่ม logic เฉพาะ component
```

### กฎที่ 8: ไม่มีไฟล์ index.ts

ต้อง import จากไฟล์เฉพาะเท่านั้น ห้ามใช้ barrel exports

```typescript
// ✅ ดี: import ตรง
import { ActivityList } from './ActivityList/ActivityList'
import type { ActivityListProps } from './ActivityList/types'
import { useDashboardStats } from './api/queries'

// ❌ ไม่ดี: ใช้ barrel exports
import { ActivityList } from './ActivityList'
import { useDashboardStats } from './api'
```

**ทำไมถึงไม่ใช้ index.ts?**
- ✅ โครงสร้างง่ายขึ้น - ไฟล์น้อยลง
- ✅ import ชัดเจน - เห็นที่มาของโค้ดชัดเจน
- ✅ ไม่ต้องดูแล index - ไม่ต้องคอยเพิ่ม/ลบ export
- ✅ IDE ทำงานได้ดี - jump to definition ไปไฟล์จริงทันที
- ✅ debug ง่าย - stack trace ชี้ไปยังไฟล์ต้นฉบับตรงๆ

---

## การจัดระเบียบ Types

### Smart Component Types

**ตำแหน่ง**: `[SmartComponent]/types.ts`

**เนื้อหา**: Types ทั้งหมดที่เกี่ยวข้องกับ smart component นั้น

```typescript
// features/dashboard/ActivityList/types.ts

// Component props
export interface ActivityListProps {
	filters?: ActivityFilters
	onActivityClick?: (id: string) => void
}

// Domain types เฉพาะ component นี้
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

// Internal types (ไม่จำเป็นต้อง export ถ้าใช้ภายใน component เท่านั้น)
interface ActivityItemStyle {
	backgroundColor: string
	textColor: string
}
```

**การใช้งาน**:

```typescript
// import จาก types.ts โดยตรง
import type { ActivityListProps, Activity } from './types'
```

### Dumb Component Types

**ตำแหน่ง**: กำหนด inline ในไฟล์คอมโพเนนต์

**เนื้อหา**: เฉพาะ props ของคอมโพเนนต์ (พยายามให้เรียบง่าย)

```typescript
// features/dashboard/components/StatCard.tsx

// ✅ กำหนด type inline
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

### API Types

**ตำแหน่ง**: `api/types.ts`

**เนื้อหา**: เฉพาะ types ของ API request/response เท่านั้น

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

### ลำดับชั้นของ Types

```text
features/dashboard/
│
├── ActivityList/
│   └── types.ts              # Types เฉพาะ ActivityList
│
├── StatsSection/
│   └── types.ts              # Types เฉพาะ StatsSection
│
├── components/
│   ├── StatCard.tsx          # Inline types
│   └── ActivityItem.tsx      # Inline types
│
└── api/
		└── types.ts              # เฉพาะ API request/response types
```

---

## การจัดระเบียบ API Layer

### โครงสร้าง

```text
features/dashboard/api/
├── service.ts            # HTTP client methods (axios/fetch calls)
├── queries.ts            # useQuery hooks ทั้งหมด
├── mutations.ts          # useMutation hooks ทั้งหมด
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

### queries.ts - useQuery Hooks ทั้งหมด

```typescript
// features/dashboard/api/queries.ts
import { useQuery } from '@tanstack/react-query'
import { dashboardApi } from './service'
import type { DashboardStatsResponse, ActivityResponse } from './types'

/**
 * ดึงสถิติของ dashboard
 * และ refetch อัตโนมัติทุก 60 วินาที
 */
export function useDashboardStats() {
	return useQuery<DashboardStatsResponse>({
		queryKey: ['dashboard', 'stats'],
		queryFn: dashboardApi.getStats,
		staleTime: 5 * 60 * 1000, // 5 นาที
		refetchInterval: 60 * 1000, // refetch ทุก 60 วินาที
	})
}

/**
 * ดึงรายการกิจกรรมของ dashboard
 */
export function useDashboardActivities(page = 1, limit = 10) {
	return useQuery<ActivityResponse[]>({
		queryKey: ['dashboard', 'activities', page, limit],
		queryFn: () => dashboardApi.getActivities({ page, limit }),
		staleTime: 5 * 60 * 1000,
	})
}

/**
 * ดึงรายการ providers ของ dashboard
 */
export function useDashboardProviders() {
	return useQuery({
		queryKey: ['dashboard', 'providers'],
		queryFn: dashboardApi.getProviders,
		staleTime: 5 * 60 * 1000,
	})
}
```

### mutations.ts - useMutation Hooks ทั้งหมด

```typescript
// features/dashboard/api/mutations.ts
import { useMutation, useQueryClient } from '@tanstack/react-query'
import { dashboardApi } from './service'
import type { UpdateDashboardRequest } from './types'

/**
 * อัปเดตสถิติของ dashboard
 * และ invalidate stats query เมื่อสำเร็จ
 */
export function useUpdateDashboardStats() {
	const queryClient = useQueryClient()

	return useMutation({
		mutationFn: (data: UpdateDashboardRequest) => dashboardApi.updateStats(data),
		onSuccess: () => {
			// invalidate และ refetch stats
			queryClient.invalidateQueries({ queryKey: ['dashboard', 'stats'] })
		},
	})
}
```

### การใช้งานใน Smart Components

Hooks ของ smart component จะ wrap API hooks และเพิ่ม logic เฉพาะ component เข้าไป

```typescript
// features/dashboard/ActivityList/hooks/useActivityList.ts
import { useDashboardActivities } from '../../api/queries'
import type { UseActivityListReturn, Activity } from '../types'
import { transformActivity } from '../utils'

/**
 * Hook ของ ActivityList
 * wrap API hook และเพิ่ม logic เฉพาะ component
 */
export function useActivityList(): UseActivityListReturn {
	const { data, isLoading, error, refetch } = useDashboardActivities()

	// แปลง API response เป็นรูปแบบที่ component ใช้
	const activities: Activity[] = data?.map(transformActivity) ?? []

	// ใส่ logic เฉพาะ component เพิ่มได้ที่นี่
	const filteredActivities = activities.filter(/* ... */)

	return {
		activities: filteredActivities,
		isLoading,
		error,
		refetch,
	}
}
```

**ลำดับการไหลของข้อมูล (Data Flow)**:

```text
api/queries.ts (useDashboardActivities)
			 ↓ [HTTP call ไปยัง API]
SmartComponent/hooks/useActivityList.ts
			 ↓ [แปลงข้อมูล, เพิ่ม logic]
SmartComponent/Component.tsx
			 ↓ [Render UI]
```

---

## ตัวอย่าง

### ตัวอย่างที่ 1: Dashboard Feature แบบครบชุด

```text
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

**ตัวอย่างไฟล์**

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

	// แปลง API response เป็น domain model ของ component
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

// ✅ type inline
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

// ✅ type inline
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

**การใช้งานใน App Router**:

```typescript
// app/[locale]/dashboard/page.tsx
import { DashboardContainer } from '@/features/dashboard/DashboardContainer/DashboardContainer'

export default function DashboardPage() {
	return <DashboardContainer />
}
```

### ตัวอย่างที่ 2: Settings Feature

```text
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

### ตัวอย่างที่ 3: Login Feature แบบง่าย

```text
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

### Tree 1: Component นี้ควรไปอยู่ที่ไหน?

```text
คอมโพเนนต์เป็น pure presentation หรือไม่?
│
├─ ใช่ (props เข้า, JSX ออก, ไม่มี logic)
│   └─> components/[Component].tsx (พร้อม inline types)
│
└─ ไม่ (มีการดึงข้อมูล, state หรือ business logic)
		└─> [Component]/
				├── [Component].tsx
				├── hooks/
				└── types.ts
```

### Tree 2: Type นี้ควรไปอยู่ที่ไหน?

```text
Type นี้เป็นประเภทไหน?

├─ API Request/Response type?
│   └─> api/types.ts

├─ Smart component type (props, domain, hook returns)?
│   └─> [SmartComponent]/types.ts

├─ Dumb component props?
│   └─> inline ในไฟล์คอมโพเนนต์

└─ ใช้ข้ามหลาย features?
		└─> src/types/
```

### Tree 3: Logic นี้ควรอยู่ที่ไหน?

```text
จะวาง logic ตรงไหน?

├─ HTTP call / API client method?
│   └─> api/service.ts

├─ React Query hook (useQuery/useMutation)?
│   └─> api/queries.ts หรือ api/mutations.ts

├─ data hook เฉพาะ component?
│   └─> [SmartComponent]/hooks/use[Component]Data.ts
│       (wrap api/ hook, แปลงข้อมูล)

├─ business logic เฉพาะ component?
│   └─> [SmartComponent]/hooks/use[Component]Logic.ts

├─ orchestration (รวมหลาย hooks)?
│   └─> [SmartComponent]/hooks/use[Component]Controller.ts

├─ pure utility function (ไม่มี hooks)?
│   └─> [SmartComponent]/utils.ts

└─ ใช้ร่วมทั้ง feature?
		└─> features/[feature]/utils/
```

### Tree 4: เมื่อ Smart Component ซับซ้อนขึ้น

```text
Component ต้องมี sub-components หรือไม่?

├─ Sub-component เป็น DUMB (pure UI)
│   └─> features/[feature]/components/[SubComponent].tsx
│       (พร้อม inline types)

└─ Sub-component เป็น SMART (มี logic)
		└─> features/[feature]/[SubComponent]/
				├── [SubComponent].tsx
				├── hooks/
				└── types.ts
```

### Tree 5: ควรดึงออกไปเป็น Shared เมื่อไร?

```text
มีคอมโพเนนต์กี่ตัวที่ใช้สิ่งนี้?

├─ ใช้โดย 1 component ใน 1 feature
│   └─> เก็บไว้ในโฟลเดอร์ของ component นั้น

├─ ใช้โดย 2+ components ใน feature เดียวกัน
│   ├─ ถ้าเป็น dumb → features/[feature]/components/
│   └─ ถ้าเป็น smart → features/[feature]/[Component]/

└─ ใช้ข้ามหลาย features
		├─ ถ้าเป็น dumb → src/components/[Component].tsx
		└─ ถ้าเป็น smart → src/components/[Component]/
								├── [Component].tsx
								├── hooks/
								└── types.ts
```

---

## คู่มือ Migration

### ขั้นที่ 1: จัดประเภทคอมโพเนนต์

ตรวจคอมโพเนนต์แต่ละตัวแล้วจัดเป็นหมวดหมู่:

```typescript
// ✅ Smart (ต้องมีโฟลเดอร์ + types.ts)
- มี useQuery/useMutation
- มี useState หลายตัว
- มี useEffect พร้อม logic
- มี business calculations

// ✅ Dumb (ไฟล์เดียว + inline types)
- แค่ render props
- ไม่มีการดึงข้อมูล
- ไม่มี business logic
- มีเงื่อนไข render ง่ายๆ
```

### ขั้นที่ 2: สร้างโครงสร้างโฟลเดอร์

```bash
# สำหรับ smart component หลักที่ feature root (main component)
mkdir -p features/[feature]/[MainComponent]/hooks
touch features/[feature]/[MainComponent]/types.ts

# สำหรับ smart component อื่นๆ
mkdir -p features/[feature]/[SmartComponent]/hooks
touch features/[feature]/[SmartComponent]/types.ts

# สร้างโฟลเดอร์ components และ api
mkdir features/[feature]/components
mkdir -p features/[feature]/api
```

### ขั้นที่ 3: สร้าง API Layer

```bash
cd features/[feature]/api
touch service.ts queries.ts mutations.ts types.ts
```

### ขั้นที่ 4: ลบไฟล์ index.ts ทั้งหมด

```bash
# ลบ barrel exports ทั้งหมด
find features/[feature] -name "index.ts" -delete
```

### ขั้นที่ 5: ย้ายคอมโพเนนต์

```bash
# ย้าย smart components ไปอยู่ในโฟลเดอร์ของมันเอง
mkdir features/[feature]/SmartComponent
mv components/SmartComponent.tsx features/[feature]/SmartComponent/

# ย้าย dumb components ไปอยู่ใน components/
mv components/DumbComponent.tsx features/[feature]/components/
```

### ขั้นที่ 6: แยก logic ออกจากคอมโพเนนต์

สำหรับ smart component แต่ละตัว:

```bash
# สร้าง hooks
touch [SmartComponent]/hooks/use[SmartComponent]Data.ts
touch [SmartComponent]/hooks/use[SmartComponent]Controller.ts

# สร้าง types
touch [SmartComponent]/types.ts

# ย้าย logic ออกจากไฟล์คอมโพเนนต์ไปยัง hooks
# - ดึงข้อมูล → use[X]Data.ts
# - business logic → use[X]Logic.ts
# - orchestration → use[X]Controller.ts
```

### ขั้นที่ 7: สร้าง API Hooks

ย้าย `useQuery`/`useMutation` ทั้งหมดไปอยู่ใน API layer

```typescript
// เดิม: features/dashboard/hooks/useDashboardStats.ts
// ใหม่: features/dashboard/api/queries.ts

export function useDashboardStats() {
	return useQuery({
		queryKey: ['dashboard', 'stats'],
		queryFn: dashboardApi.getStats,
	})
}
```

### ขั้นที่ 8: ปรับ import ให้เป็น path ตรง

```typescript
// ก่อน (ใช้ index.ts)
import { ActivityList } from './ActivityList'
import type { ActivityListProps } from './ActivityList'
import { useActivityList } from './hooks'

// หลัง (import ตรงจากไฟล์)
import { ActivityList } from './ActivityList/ActivityList'
import type { ActivityListProps } from './ActivityList/types'
import { useActivityList } from './ActivityList/hooks/useActivityList'
```

### ขั้นที่ 9: ตั้งค่า path aliases ใน tsconfig.json (ตัวเลือก)

สำหรับ import ที่อ่านง่ายขึ้น สามารถใช้ path aliases ได้:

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

แล้วสามารถ import แบบนี้ได้:

```typescript
import { ActivityList } from '@/features/dashboard/ActivityList/ActivityList'
```

---

## แนวทางปฏิบัติที่ดี (Best Practices)

### 1. เริ่มง่ายก่อน แล้วค่อยแยกเมื่อจำเป็น

เริ่มจากคอมโพเนนต์ใน `components/` ก่อน เมื่อเริ่มมี logic มากขึ้นค่อยเลื่อนขั้นเป็น smart component

```bash
# เริ่มต้น
components/ActivityList.tsx

# เมื่อเริ่มต้องดึงข้อมูล → เลื่อนขั้นเป็น smart component
mkdir ActivityList/
mv components/ActivityList.tsx ActivityList/
mkdir ActivityList/hooks/
touch ActivityList/types.ts
```

### 2. ให้แต่ละคอมโพเนนต์มีหน้าที่เดียว

แต่ละคอมโพเนนต์ควรมีความรับผิดชอบเดียว ถ้าไฟล์ยาวมากกว่า ~200 บรรทัด ควรพิจารณาแยกย่อย

### 3. ให้ความสำคัญกับ Colocation มากกว่า Hierarchy

โค้ดที่เกี่ยวข้องกันควรจะอยู่ใกล้กัน: hooks, types, utils ของคอมโพเนนต์หนึ่งๆ ควรอยู่ในโฟลเดอร์เดียวกัน

### 4. ตั้งชื่ออย่างสม่ำเสมอ

```typescript
// ชื่อไฟล์คอมโพเนนต์
ActivityList.tsx

// Hook ของคอมโพเนนต์
useActivityList.ts

// Controller ของคอมโพเนนต์
useActivityListController.ts

// Types ของคอมโพเนนต์
types.ts (ไม่ใช่ activityListTypes.ts)

// Utilities ของคอมโพเนนต์
utils.ts (ไม่ใช่ activityListUtils.ts)
```

### 5. เขียนเอกสารให้คอมโพเนนต์ที่ซับซ้อน

เพิ่ม JSDoc ให้คอมโพเนนต์ที่ซับซ้อน:

```typescript
/**
 * ActivityList Component
 *
 * แสดงรายการกิจกรรมล่าสุดพร้อมตัวกรองและอัปเดตแบบเรียลไทม์
 *
 * คุณสมบัติ:
 * - รีเฟรชอัตโนมัติทุก 30 วินาที
 * - กรองตามประเภทกิจกรรมได้
 * - มี infinite scroll pagination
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

### 6. ใช้ TypeScript อย่างเข้มงวด

กำหนดชนิดของ props ให้ชัดเจนสำหรับทุกคอมโพเนนต์

```typescript
// Smart component - types อยู่ใน types.ts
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

### 7. ใช้ Import แบบตรงเพื่อความชัดเจน

```typescript
// ✅ ดี: ชัดเจน
import { ActivityList } from './ActivityList/ActivityList'
import type { ActivityListProps } from './ActivityList/types'
import { useDashboardStats } from './api/queries'

// จะเห็นทันทีว่า:
// - ActivityList อยู่ในไฟล์ ActivityList/ActivityList.tsx
// - Types อยู่ใน ActivityList/types.ts
// - API hook อยู่ใน api/queries.ts
```

### 8. รักษา Dumb Components ให้เรียบง่าย

ถ้า dumb component เริ่มมี props เยอะมาก (>3) หรือ logic เริ่มซับซ้อน ควรพิจารณาเลื่อนเป็น smart component

```typescript
// ⚠️ เริ่มซับซ้อนเกินไปสำหรับ dumb component
interface ComplexCardProps {
	data: ComplexData
	onSave: (data: ComplexData) => Promise<void>
	onDelete: () => Promise<void>
	onEdit: () => void
	validationRules: ValidationRule[]
	isEditing: boolean
}

// ✅ เลื่อนเป็น smart component
ComplexCard/
	ComplexCard.tsx
	hooks/
		useComplexCard.ts
	types.ts
```

### 9. แยก Hook ตาม concern

```text
// ✅ ดี: แยกตามหน้าที่ชัดเจน
hooks/
	useActivityList.ts        // ดึงข้อมูล
	useActivityFilters.ts     // จัดการ filter
	useActivityController.ts  // orchestration

// ❌ แย่: เอาทุกอย่างไว้ใน hook เดียว
hooks/
	useActivityList.ts        // ทำทุกอย่าง
```

### 10. ห่อ API Hooks ด้วย Component Hooks

อย่าใช้ API hooks โดยตรงในคอมโพเนนต์ ให้ห่อด้วย hooks เฉพาะคอมโพเนนต์ก่อน

```typescript
// ❌ แย่: ใช้ API hook โดยตรงใน component
export function ActivityList() {
	const { data } = useDashboardActivities()  // API hook
	// ...
}

// ✅ ดี: ห่อ API hook ด้วย component hook
export function ActivityList() {
	const { activities } = useActivityList()  // Component hook
	// ...
}

// ActivityList/hooks/useActivityList.ts
export function useActivityList() {
	const { data } = useDashboardActivities()  // API hook

	// แปลงข้อมูลและเพิ่ม logic
	const activities = data?.map(transform)

	return { activities }
}
```

---

## Anti-Patterns

### ❌ ใช้ index.ts ทำ Barrel Exports

```text
// ❌ แย่
ActivityList/
	ActivityList.tsx
	types.ts
	index.ts              # ห้ามสร้างไฟล์นี้

// ✅ ดี
ActivityList/
	ActivityList.tsx
	types.ts              # ไม่มี index.ts
```

### ❌ ซ้อน Smart Components

```text
// ❌ แย่
StatsSection/
	components/
		StatCard/              # Smart component ซ้อนอยู่ข้างใน
			StatCard.tsx
			hooks/

// ✅ ดี
StatsSection/              # Smart component
StatCard/                  # Smart component (อยู่ระดับ root)
```

### ❌ สร้างโฟลเดอร์ให้ Dumb Components

```text
// ❌ แย่
components/
	Header/
		Header.tsx
		types.ts

// ✅ ดี
components/
	Header.tsx             # inline types
```

### ❌ แยกไฟล์ types.ts สำหรับ Dumb Components

```text
// ❌ แย่
components/
	StatCard.tsx
	types.ts               # types แยกไฟล์

// ✅ ดี
components/
	StatCard.tsx           # inline types
```

### ❌ ผสม Smart และ Dumb ในโฟลเดอร์เดียวกัน

```text
// ❌ แย่
components/
	Header.tsx             # Dumb
	ActivityList.tsx       # Smart (มี hooks!)
	Card.tsx               # Dumb

// ✅ ดี
ActivityList/            # Smart (มีโฟลเดอร์ของตัวเอง)
	ActivityList.tsx
	hooks/
	types.ts
components/
	Header.tsx             # Dumb
	Card.tsx               # Dumb
```

### ❌ มีหลายโฟลเดอร์ components/

```text
// ❌ แย่
features/dashboard/
	components/
	ActivityList/
		components/          # ❌ ห้าม nested components

// ✅ ดี
features/dashboard/
	components/            # ✅ มีแค่อันเดียว
	ActivityList/
```

### ❌ สร้าง Entry File ที่ Feature Root

```text
// ❌ แย่
features/dashboard/
	DashboardPage.tsx      # Entry file
	components/
		ActivityList/

// ✅ ดี
features/dashboard/
	DashboardContainer/    # main component เป็น smart component
		DashboardContainer.tsx
		hooks/
		types.ts
	ActivityList/
	components/
```

### ❌ ใช้ useQuery/useMutation นอก api/

```text
// ❌ แย่
ActivityList/hooks/useActivityList.ts:
	return useQuery({...})   # เรียก useQuery ตรงๆ ใน hook ของ component

// ✅ ดี
api/queries.ts:
	export function useDashboardActivities() {
		return useQuery({...})
	}

ActivityList/hooks/useActivityList.ts:
	const { data } = useDashboardActivities()  # wrap API hook
	return { activities: transformData(data) }
```

### ❌ ผสม API Types กับ Component Types

```text
// ❌ แย่
ActivityList/types.ts:
	export interface ActivityListProps {...}     # Component
	export interface ActivityResponse {...}      # API (ผิดที่!)

// ✅ ดี
ActivityList/types.ts:
	export interface ActivityListProps {...}     # Component types

api/types.ts:
	export interface ActivityResponse {...}      # API types
```

### ❌ import จาก index.ts

```typescript
// ❌ แย่
import { ActivityList } from './ActivityList'
import { useDashboardStats } from './api'

// ✅ ดี
import { ActivityList } from './ActivityList/ActivityList'
import { useDashboardStats } from './api/queries'
```

---

## FAQ

### ถาม: ทำไมไม่ใช้ไฟล์ index.ts?

**ตอบ**:
- ✅ โครงสร้างง่ายขึ้น - ไฟล์น้อยลง
- ✅ import ชัดเจน - เห็นที่มาของโค้ดทันที
- ✅ IDE ทำงานได้ดี - "Go to definition" ไปยังไฟล์ต้นฉบับตรงๆ
- ✅ debug ง่าย - stack trace ชี้ไปยัง path จริง
- ✅ ไม่ต้องดูแล barrel exports - ไม่ต้องจำว่าลืมเพิ่ม export อะไรหรือเปล่า
- ✅ ลดโอกาสเกิด circular dependencies จากการ re-export

### ถาม: import แบบนี้จะยาวไปไหม?

**ตอบ**: อาจจะยาวขึ้นเล็กน้อย แต่ความชัดเจนที่ได้มานั้นคุ้มค่า

```typescript
// แบบมี index.ts (ไม่ชัดเจน)
import { ActivityList } from './ActivityList'

// แบบไม่มี index.ts (ชัดเจน)
import { ActivityList } from './ActivityList/ActivityList'
```

`/ActivityList` ที่เพิ่มเข้ามาทำให้รู้ทันทีว่าคอมโพเนนต์อยู่ไฟล์ไหน และยังสามารถใช้ path alias ใน `tsconfig.json` เพื่อลดความยาวของ path ได้

### ถาม: ถ้า dumb component มีคอมโพเนนต์เดียวใช้ ต้องย้ายไป components/ ไหม?

**ตอบ**: ใช่ ยังคงเก็บไว้ในโฟลเดอร์ `components/` พร้อม inline types แม้ตอนนี้จะใช้แค่ที่เดียว เพราะในอนาคตอาจถูกนำไปใช้ซ้ำ และการจัดรูปแบบให้สอดคล้องกันช่วยลดความสับสน

### ถาม: smart component import smart component อื่นได้ไหม?

**ตอบ**: ได้ สามารถ import smart component ตัวอื่นที่อยู่ระดับเดียวกันได้เลย

```typescript
// features/dashboard/DashboardContainer/DashboardContainer.tsx
import { ActivityList } from '../ActivityList/ActivityList'
import { StatsSection } from '../StatsSection/StatsSection'
```

### ถาม: smart component ควรมีไฟล์ types.ts เสมอหรือไม่?

**ตอบ**: ควรมีเสมอ แม้ตอนนี้จะมีแค่ props อย่างเดียวก็ยังควรสร้าง `types.ts` เพื่อรองรับการขยายในอนาคตและรักษาความสม่ำเสมอ

```typescript
// SmartComponent/types.ts
export interface SmartComponentProps {
	id: string
}

// แม้จะมีแค่นี้ก็ควรสร้างไฟล์
```

### ถาม: ใช้ useQuery ตรงๆ ใน component hook ได้ไหม?

**ตอบ**: ไม่ได้ ทุก `useQuery`/`useMutation` ต้องอยู่ใน `api/queries.ts` หรือ `api/mutations.ts` เท่านั้น ส่วน hooks ของคอมโพเนนต์ควร wrap API hooks อีกที

```typescript
// ❌ แย่
// ActivityList/hooks/useActivityList.ts
export function useActivityList() {
	return useQuery({...})  // เรียก useQuery ตรงๆ
}

// ✅ ดี
// api/queries.ts
export function useDashboardActivities() {
	return useQuery({...})
}

// ActivityList/hooks/useActivityList.ts
export function useActivityList() {
	const { data } = useDashboardActivities()  // wrap API hook
	return { activities: transform(data) }
}
```

### ถาม: hooks ที่ใช้ข้ามหลาย features ควรอยู่ที่ไหน?

**ตอบ**: ให้อยู่ใน `src/hooks/`

```text
src/hooks/
	useDebounce.ts         # ใช้ข้ามหลาย features
	useLocalStorage.ts     # ใช้ข้ามหลาย features

features/dashboard/
	ActivityList/
		hooks/
			useActivityList.ts # ใช้เฉพาะ dashboard
```

### ถาม: ควรสร้าง utils.ts เมื่อไร?

**ตอบ**: ควรสร้างเมื่อมีฟังก์ชัน utility ที่เป็นฟังก์ชันล้วน (ไม่มี hooks) และใช้เฉพาะคอมโพเนนต์นั้น

```typescript
// ActivityList/utils.ts
export function getItemStyles(type: string): string {...}
export function formatTime(timestamp: string): string {...}
export function sortActivities(activities: Activity[]): Activity[] {...}
```

### ถาม: ถ้ามี type ที่ต้องใช้ร่วมกันระหว่าง smart และ dumb component ล่ะ?

**ตอบ**: export type นั้นจาก `types.ts` ของ smart component แล้วไป import ใน dumb component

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

### ถาม: API types ควรตรงกับ component types 1:1 ไหม?

**ตอบ**: ไม่จำเป็น ควรแปลง API types ให้เป็น domain types ที่เหมาะกับการใช้งานใน UI

```typescript
// api/types.ts - API response
export interface ActivityResponse {
	id: string
	title: string
	timestamp: string      // ISO string จาก API
	type: string
}

// ActivityList/types.ts - Domain model ของ component
export interface Activity {
	id: string
	title: string
	time: string           // แปลงเป็นรูปแบบที่แสดงผลใน UI
	type: ActivityType     // type ที่เข้มงวดกว่า
	icon: React.ReactNode  // เพิ่ม field สำหรับ UI
}

// แปลงใน hook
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

## สรุป

### หลักการสำคัญ

1. **Smart components** (มี logic) ต้องมีโฟลเดอร์ของตัวเองพร้อม `types.ts` ที่ feature root
2. **Dumb components** (เป็น UI ล้วน) ต้องเป็นไฟล์เดียวใน `components/` พร้อม inline types
3. **หนึ่งโฟลเดอร์ `components/` ต่อ feature เท่านั้น** - ห้าม nested
4. **โครงสร้างแบบ flat** - smart components ทั้งหมดอยู่ระดับเดียวกัน
5. **ไม่มี entry file** - คอมโพเนนต์หลักเป็นโฟลเดอร์ smart component
6. **Types ระดับ component** - smart component แต่ละตัวมี `types.ts` ของตัวเอง
7. **Inline types สำหรับ dumb components** - ให้ง่ายและตรงจุด
8. **useQuery/useMutation ทั้งหมดต้องอยู่ใน api/** - รวมศูนย์ data layer
9. **ไม่มีไฟล์ index.ts** - ใช้ import แบบตรง ชัดเจน
10. **เน้น colocation** - โค้ดที่เกี่ยวข้องกันต้องอยู่ใกล้กัน
11. **Controller = Hook** - orchestration logic ควรอยู่ใน hooks/

### รูปแบบโครงสร้างไฟล์

```text
features/[feature]/
├── [MainSmartComponent]/      # ไม่มี entry file, main เป็น smart component
│   ├── [MainSmartComponent].tsx
│   ├── hooks/
│   └── types.ts
├── [SmartComponent1]/         # smart components อื่นๆ
│   ├── [SmartComponent1].tsx
│   ├── hooks/
│   └── types.ts
├── components/                # โฟลเดอร์ dumb components เพียงอันเดียว
│   ├── DumbComponent1.tsx    # inline types
│   └── DumbComponent2.tsx    # inline types
└── api/                       # data layer รวมศูนย์
		├── service.ts            # HTTP calls
		├── queries.ts            # useQuery hooks ทั้งหมด
		├── mutations.ts          # useMutation hooks ทั้งหมด
		└── types.ts              # API request/response types
```

### รูปแบบการ import

```typescript
// import แบบตรง (ไม่มี index.ts)
import { ActivityList } from './ActivityList/ActivityList'
import type { ActivityListProps } from './ActivityList/types'
import { useDashboardStats } from './api/queries'
import { DashboardHeader } from './components/DashboardHeader'
```

### การจัดระเบียบ Types

```text
SmartComponent/types.ts        # Types เฉพาะ component
components/Component.tsx       # inline types
api/types.ts                   # เฉพาะ API types
```

### ลำดับการไหลของข้อมูล (Data Flow)

```text
api/service.ts
		 ↓ [HTTP call]
api/queries.ts (useDashboardStats)
		 ↓ [React Query]
SmartComponent/hooks/useComponentData.ts
		 ↓ [แปลงข้อมูล + logic เฉพาะ component]
SmartComponent/Component.tsx
		 ↓ [Render]
components/DumbComponent.tsx (รับ props)
```

สถาปัตยกรรมนี้ช่วยให้มี convention ที่ชัดเจน, import ที่ explicit, ลดการตัดสินใจซ้ำๆ และสามารถ scale จาก feature เล็กๆ ไปถึง feature ขนาดใหญ่ได้โดยยังรักษาความสม่ำเสมอ และแยกขอบเขตความรับผิดชอบได้ดี

