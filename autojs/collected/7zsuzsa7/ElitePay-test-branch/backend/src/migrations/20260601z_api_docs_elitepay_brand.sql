SET @gateway_api_docs_exists := (
  SELECT COUNT(*)
  FROM information_schema.TABLES
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'gateway_api_docs'
);

SET @gateway_api_docs_zh_exists := (
  SELECT COUNT(*)
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'gateway_api_docs'
    AND COLUMN_NAME = 'content_markdown_zh'
);

SET @elitepay_api_docs_sql := IF(
  @gateway_api_docs_exists = 1 AND @gateway_api_docs_zh_exists = 1,
  "UPDATE gateway_api_docs
   SET
     title = REPLACE(REPLACE(REPLACE(REPLACE(title, 'PayGPO', 'ElitePay'), 'payGPO', 'ElitePay'), 'PAYGPO', 'ElitePay'), 'paygpo', 'ElitePay'),
     content_markdown = CASE
       WHEN content_markdown IS NULL THEN NULL
       ELSE REPLACE(REPLACE(REPLACE(REPLACE(content_markdown, 'PayGPO', 'ElitePay'), 'payGPO', 'ElitePay'), 'PAYGPO', 'ElitePay'), 'paygpo', 'ElitePay')
     END,
     content_markdown_zh = CASE
       WHEN content_markdown_zh IS NULL THEN NULL
       ELSE REPLACE(REPLACE(REPLACE(REPLACE(content_markdown_zh, 'PayGPO', 'ElitePay'), 'payGPO', 'ElitePay'), 'PAYGPO', 'ElitePay'), 'paygpo', 'ElitePay')
     END
   WHERE title LIKE '%PayGPO%'
      OR title LIKE '%payGPO%'
      OR title LIKE '%PAYGPO%'
      OR title LIKE '%paygpo%'
      OR content_markdown LIKE '%PayGPO%'
      OR content_markdown LIKE '%payGPO%'
      OR content_markdown LIKE '%PAYGPO%'
      OR content_markdown LIKE '%paygpo%'
      OR content_markdown_zh LIKE '%PayGPO%'
      OR content_markdown_zh LIKE '%payGPO%'
      OR content_markdown_zh LIKE '%PAYGPO%'
      OR content_markdown_zh LIKE '%paygpo%'",
  IF(
    @gateway_api_docs_exists = 1,
    "UPDATE gateway_api_docs
     SET
       title = REPLACE(REPLACE(REPLACE(REPLACE(title, 'PayGPO', 'ElitePay'), 'payGPO', 'ElitePay'), 'PAYGPO', 'ElitePay'), 'paygpo', 'ElitePay'),
       content_markdown = CASE
         WHEN content_markdown IS NULL THEN NULL
         ELSE REPLACE(REPLACE(REPLACE(REPLACE(content_markdown, 'PayGPO', 'ElitePay'), 'payGPO', 'ElitePay'), 'PAYGPO', 'ElitePay'), 'paygpo', 'ElitePay')
       END
     WHERE title LIKE '%PayGPO%'
        OR title LIKE '%payGPO%'
        OR title LIKE '%PAYGPO%'
        OR title LIKE '%paygpo%'
        OR content_markdown LIKE '%PayGPO%'
        OR content_markdown LIKE '%payGPO%'
        OR content_markdown LIKE '%PAYGPO%'
        OR content_markdown LIKE '%paygpo%'",
    "SELECT 'gateway_api_docs table not found; skipped ElitePay API docs brand migration' AS message"
  )
);

PREPARE elitepay_api_docs_stmt FROM @elitepay_api_docs_sql;
EXECUTE elitepay_api_docs_stmt;
DEALLOCATE PREPARE elitepay_api_docs_stmt;
