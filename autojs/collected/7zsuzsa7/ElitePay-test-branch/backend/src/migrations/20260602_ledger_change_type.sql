-- Extend change_type ENUM to include ledger service values
-- Old values: topup, payout, fee, adjustment, freeze, unfreeze
-- New values added: deposit_credit, payout_freeze, payout_deduct, payout_refund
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
    'payout_refund'
  ) NOT NULL;
