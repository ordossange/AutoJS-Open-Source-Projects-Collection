export const DATABASE_VERSION = 3 as const;
export const CAPTURE_PROTOCOL_VERSION = 1 as const;
export const BACKUP_VERSION = 1 as const;

export type EntityId = string;
export type IsoDateTime = string;
export type CapturePlatform = 'taobao-flash';
export type RatingValue = 'liked' | 'neutral' | 'avoid';
export type RecommendationAction = 'accepted' | 'skipped';
export type DishSource = 'recommended' | 'review' | 'manual';
export type RiskSeverity = 'high' | 'medium' | 'weak';
export type RiskLevel = 'insufficient' | 'low' | 'medium' | 'high';
export type CaptureLinkStatus = 'inbox' | 'linked';

export interface Area {
  id: EntityId;
  name: string;
  address: string | null;
  createdAt: IsoDateTime;
  updatedAt: IsoDateTime;
}

export interface Shop {
  id: EntityId;
  areaId: EntityId;
  name: string;
  normalizedName: string;
  category: string | null;
  address: string | null;
  platform: CapturePlatform;
  platformShopId: string | null;
  enabled: boolean;
  createdAt: IsoDateTime;
  updatedAt: IsoDateTime;
}

export interface Dish {
  id: EntityId;
  shopId: EntityId;
  name: string;
  normalizedName: string;
  sources: DishSource[];
  mentionCount: number;
  createdAt: IsoDateTime;
  updatedAt: IsoDateTime;
}

export interface Rating {
  id: EntityId;
  shopId: EntityId;
  value: RatingValue;
  note: string | null;
  createdAt: IsoDateTime;
}

export interface RecommendationEvent {
  id: EntityId;
  areaId: EntityId;
  shopId: EntityId;
  dishId: EntityId | null;
  action: RecommendationAction;
  categoryFilter: string | null;
  createdAt: IsoDateTime;
}

export interface RiskSignal {
  code: string;
  label: string;
  severity: RiskSeverity;
  matchedReviewCount: number;
}

export interface ReviewSample {
  text: string;
  score: number;
  signalCodes: string[];
}

export interface ShopCandidate {
  name: string;
  platformShopId: string | null;
  ocrConfidence: number | null;
}

export interface DishMention {
  name: string;
  mentionCount: number;
  sources: Exclude<DishSource, 'manual'>[];
}

export interface RiskAssessment {
  score: number;
  level: RiskLevel;
  signals: RiskSignal[];
}

export interface CaptureEnvelopeV1 {
  schemaVersion: typeof CAPTURE_PROTOCOL_VERSION;
  captureId: EntityId;
  contentFingerprint: string;
  installationId: EntityId;
  platform: CapturePlatform;
  capturedAt: IsoDateTime;
  shopCandidates: ShopCandidate[];
  screenCount: number;
  reviewCount: number;
  risk: RiskAssessment;
  samples: ReviewSample[];
  dishMentions: DishMention[];
}

export interface ReviewCapture extends CaptureEnvelopeV1 {
  areaId: EntityId | null;
  shopId: EntityId | null;
  linkStatus: CaptureLinkStatus;
  importedAt: IsoDateTime;
}

export interface Setting {
  id: 'app';
  activeAreaId: EntityId | null;
  lastSeenAppVersion: string | null;
  createdAt: IsoDateTime;
  updatedAt: IsoDateTime;
}

export interface BackupSnapshotV1 {
  areas: Area[];
  shops: Shop[];
  dishes: Dish[];
  ratings: Rating[];
  recommendationEvents: RecommendationEvent[];
  reviewCaptures: ReviewCapture[];
  settings: Setting[];
}

export interface BackupBundleV1 {
  backupVersion: typeof BACKUP_VERSION;
  databaseVersion: typeof DATABASE_VERSION;
  captureProtocolVersion: typeof CAPTURE_PROTOCOL_VERSION;
  exportedAt: IsoDateTime;
  data: BackupSnapshotV1;
}
