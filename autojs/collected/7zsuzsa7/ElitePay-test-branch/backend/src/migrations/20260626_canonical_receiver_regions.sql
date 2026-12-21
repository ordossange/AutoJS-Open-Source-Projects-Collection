-- Normalize receiver/task regions to the exact display value used by protocol
-- account region groups. This fixes mismatches such as "Bulacan" vs "BULACAN".

UPDATE gateway_receiver_accounts r
JOIN (
  SELECT UPPER(TRIM(gpo_region)) AS region_key, MIN(TRIM(gpo_region)) AS canonical_region
  FROM gpo_protocol_accounts
  WHERE gpo_region IS NOT NULL AND TRIM(gpo_region) <> ''
  GROUP BY UPPER(TRIM(gpo_region))
) pr ON (UPPER(TRIM(r.region)) COLLATE utf8mb4_general_ci) = (pr.region_key COLLATE utf8mb4_general_ci)
SET r.region = pr.canonical_region,
    r.updated_at = NOW()
WHERE r.region IS NOT NULL
  AND TRIM(r.region) <> ''
  AND (r.region COLLATE utf8mb4_general_ci) <> (pr.canonical_region COLLATE utf8mb4_general_ci);

UPDATE gateway_payout_tasks t
JOIN (
  SELECT UPPER(TRIM(gpo_region)) AS region_key, MIN(TRIM(gpo_region)) AS canonical_region
  FROM gpo_protocol_accounts
  WHERE gpo_region IS NOT NULL AND TRIM(gpo_region) <> ''
  GROUP BY UPPER(TRIM(gpo_region))
) pr ON (UPPER(TRIM(t.receiver_region)) COLLATE utf8mb4_general_ci) = (pr.region_key COLLATE utf8mb4_general_ci)
SET t.receiver_region = pr.canonical_region,
    t.updated_at = NOW()
WHERE t.receiver_region IS NOT NULL
  AND TRIM(t.receiver_region) <> ''
  AND t.status IN ('pending', 'manual')
  AND (t.receiver_region COLLATE utf8mb4_general_ci) <> (pr.canonical_region COLLATE utf8mb4_general_ci);

