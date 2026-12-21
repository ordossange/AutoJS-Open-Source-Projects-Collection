-- Backfill provider_order_id with the GPO orderNo for already-succeeded protocol
-- payouts, so they can be reconciled against gpo_account_orders. New successes are
-- written by the worker; this catches historical rows where orderNo only lived
-- inside gpo_receipt_json.

UPDATE gateway_payout_tasks
   SET provider_order_id = JSON_UNQUOTE(JSON_EXTRACT(gpo_receipt_json, '$.orderNo'))
 WHERE provider_order_id IS NULL
   AND gpo_receipt_json IS NOT NULL
   AND JSON_VALID(gpo_receipt_json)
   AND JSON_EXTRACT(gpo_receipt_json, '$.orderNo') IS NOT NULL;
