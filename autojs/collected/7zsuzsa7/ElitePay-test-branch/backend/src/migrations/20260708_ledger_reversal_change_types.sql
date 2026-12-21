-- Add reversal change types for admin status corrections:
--   payout_reversal  — a succeeded payout was charged back (回冲): refund amount+fee to available
--   deposit_reversal — a succeeded deposit never arrived (未到账): debit net_amount from available
-- Keep all existing values so the MODIFY doesn't drop any.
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
    'deposit_reversal'
  ) NOT NULL;
