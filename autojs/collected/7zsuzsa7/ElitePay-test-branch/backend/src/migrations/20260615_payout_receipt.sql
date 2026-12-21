-- Receipt data for GPO protocol payouts (Pa-Cash In).
-- Stores the raw GPO /ecOrder/order success response so the frontend can render a
-- GPO-style receipt image (收据 button) on a completed task.
-- Auto-applied by the migration runner; IF NOT EXISTS keeps it idempotent.

ALTER TABLE gateway_payout_tasks
  ADD COLUMN IF NOT EXISTS gpo_receipt_json TEXT NULL
    COMMENT 'Raw GPO ecOrder/order success response (orderNo, transAmount, convenienceFee, money, identifier, payDate/Time...) for receipt rendering'
    AFTER result_message;
