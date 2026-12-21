SET @gateway_api_docs_exists := (
  SELECT COUNT(*)
  FROM information_schema.TABLES
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'gateway_api_docs'
);

SET @elitepay_api_docs_slug_sql := IF(
  @gateway_api_docs_exists = 1,
  "UPDATE gateway_api_docs d
   LEFT JOIN gateway_api_docs existing
     ON existing.slug = 'elitepay-gateway-api'
   SET d.slug = 'elitepay-gateway-api'
   WHERE d.slug = 'paygpo-gateway-api'
     AND existing.id IS NULL",
  "SELECT 'gateway_api_docs table not found; skipped ElitePay API docs slug migration' AS message"
);

PREPARE elitepay_api_docs_slug_stmt FROM @elitepay_api_docs_slug_sql;
EXECUTE elitepay_api_docs_slug_stmt;
DEALLOCATE PREPARE elitepay_api_docs_slug_stmt;
