/**
 * 客户管理（crm）业务层。
 *
 * 对外只暴露三块能力：
 * - 客户数据表与积分账本（`store.ts`）—— 模式、工具、CLI、gateway 共用同一套读写；
 * - 客户通知（`notify.ts`）—— 经常驻 gateway 的出站队列投递；
 * - 管理员积分加减（`points-admin.ts`）—— crm 模式 `/pjf` / `/mjf`。
 *
 * 这一层**不依赖** TUI / CLI / Agent，便于单独测试；gateway 反向依赖它做积分门控。
 */
export {
  BIND_TTL_MS,
  CRM_SEGMENTS,
  CRM_SEGMENT_LABELS,
  CRM_STATUS_LABELS,
  DEFAULT_INITIAL_POINTS,
  DEFAULT_TRADE_POINT_COST,
  adjustPoints,
  appendLedger,
  canReceiveTrade,
  crmBindsFile,
  crmCustomersFile,
  crmLedgerFile,
  crmStats,
  findCustomer,
  findPendingBind,
  initialPoints,
  loadCustomers,
  loadPendingBinds,
  readLedger,
  recordTradePush,
  removeCustomer,
  removePendingBind,
  savePendingBind,
  setPoints,
  syncCustomersFromRoles,
  tradePointCost,
  upsertCustomer,
  type CrmCustomer,
  type CrmLedgerEntry,
  type CrmSegment,
  type CrmStats,
  type CrmStatus,
  type CustomerSeed,
  type PendingBind,
  type PointResult,
  type ReceiveDecision,
  type UpsertCustomerInput,
} from "./store";
export {
  describeNotifyResult,
  notifyCustomers,
  resolveNotifyTargets,
  type NotifyInput,
  type NotifyResult,
  type NotifySkipped,
} from "./notify";
export {
  broadcastAnnouncement,
  resolveCustomerTarget,
  sendToCustomer,
  type AnnounceOutcome,
  type NotifySender,
  type TargetResolution,
} from "./announce";
export {
  adjustCustomerPoints,
  type PointsAdminOutcome,
} from "./points-admin";
export {
  CUSTOMER_COMMANDS,
  CUSTOMER_COMMAND_COOLDOWN_MS,
  CUSTOMER_MESSAGE_COOLDOWN_MS,
  balanceReply,
  createCustomerResponder,
  isCustomerCommand,
  type CustomerReplyInput,
  type CustomerResponder,
} from "./replies";
