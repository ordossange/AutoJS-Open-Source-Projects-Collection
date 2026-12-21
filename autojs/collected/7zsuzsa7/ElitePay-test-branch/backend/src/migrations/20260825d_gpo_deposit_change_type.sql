-- GPO 代收(存款收银台)记账所需的 change_type 枚举值。
-- deposit.service.creditDeposit 写 gateway_merchant_balance_logs.change_type='deposit_success'
-- (与代收 payin 的 'deposit_credit' 口径不同、ref_type 也不同,不冲突)。
-- 原枚举无该值 → 严格模式下 INSERT 会报错。此处 MODIFY 加入,保留所有既有值。
-- 可重跑:MODIFY 幂等(重复执行只是把列设成同一枚举)。保留全部旧值,避免丢值。
ALTER TABLE gateway_merchant_balance_logs
  MODIFY COLUMN change_type ENUM(
    'topup',
    'payout',
    'fee',
    'adjustment',
    'freeze',
    'unfreeze',
    'deposit_credit',
    'payout_freeze',
    'payout_deduct',
    'payout_refund',
    'payout_reversal',
    'deposit_reversal',
    'deposit_success'
  ) NOT NULL;
