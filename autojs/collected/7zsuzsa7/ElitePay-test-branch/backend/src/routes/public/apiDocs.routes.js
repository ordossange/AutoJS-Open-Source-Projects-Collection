const router = require('express').Router();
const db = require('../../config/db');

function selectFields() {
  return `
    d.id, d.title, d.slug, d.version, d.content_markdown, d.content_markdown_zh, d.status, d.published_at,
    d.created_at, d.updated_at
  `;
}

function mapDoc(row) {
  if (!row) return null;
  return {
    ...row,
    content_markdown: row.content_markdown || '',
    content_markdown_zh: row.content_markdown_zh || '',
  };
}

async function fetchLatest() {
  const [rows] = await db.query(
    `SELECT ${selectFields()}
     FROM gateway_api_docs d
     WHERE d.status = 'published'
     ORDER BY d.published_at DESC, d.updated_at DESC, d.id DESC
     LIMIT 1`
  );
  return mapDoc(rows[0]);
}

router.get('/latest', async (req, res) => {
  try {
    const doc = await fetchLatest();
    if (!doc) return res.fail('Not found', 404);
    res.ok(doc);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/:slug', async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT ${selectFields()}
       FROM gateway_api_docs d
       WHERE d.slug = ? AND d.status = 'published'
       LIMIT 1`,
      [req.params.slug]
    );
    const doc = mapDoc(rows[0]);
    if (!doc) return res.fail('Not found', 404);
    res.ok(doc);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
