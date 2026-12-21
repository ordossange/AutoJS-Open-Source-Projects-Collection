const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');

router.use(adminAuth);

function normalizeSlug(value, fallback = '') {
  const raw = String(value || fallback || '').trim().toLowerCase();
  return raw
    .replace(/[^a-z0-9]+/g, '-')
    .replace(/^-+|-+$/g, '');
}

function normalizeStatus(value, fallback = 'draft') {
  return ['draft', 'published'].includes(value) ? value : fallback;
}

function selectFields() {
  return `
    d.id, d.title, d.slug, d.version, d.content_markdown, d.content_markdown_zh, d.status, d.published_at,
    d.created_by, d.updated_by, d.created_at, d.updated_at,
    cb.username AS created_by_username,
    ub.username AS updated_by_username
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

async function fetchDocById(id) {
  const [rows] = await db.query(
    `SELECT ${selectFields()}
     FROM gateway_api_docs d
     LEFT JOIN gateway_admin_users cb ON cb.id = d.created_by
     LEFT JOIN gateway_admin_users ub ON ub.id = d.updated_by
     WHERE d.id = ?`,
    [id]
  );
  return mapDoc(rows[0]);
}

router.get('/', async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT ${selectFields()}
       FROM gateway_api_docs d
       LEFT JOIN gateway_admin_users cb ON cb.id = d.created_by
       LEFT JOIN gateway_admin_users ub ON ub.id = d.updated_by
       ORDER BY d.id DESC`
    );
    res.ok({ list: rows.map(mapDoc) });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/:id', async (req, res) => {
  try {
    const doc = await fetchDocById(req.params.id);
    if (!doc) return res.fail('Not found', 404);
    res.ok(doc);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/', async (req, res) => {
  const title = String(req.body.title || '').trim();
  const slug = normalizeSlug(req.body.slug, title);
  const version = String(req.body.version || '1.0.0').trim() || '1.0.0';
  const contentMarkdown = String(req.body.content_markdown || '').trim();
  const contentMarkdownZh = req.body.content_markdown_zh !== undefined
    ? String(req.body.content_markdown_zh || '').trim()
    : '';

  if (!title) return res.fail('title is required');
  if (!slug) return res.fail('slug is required');

  try {
    const [result] = await db.query(
      `INSERT INTO gateway_api_docs
        (title, slug, version, content_markdown, content_markdown_zh, status, published_at, created_by, updated_by)
       VALUES (?, ?, ?, ?, ?, 'draft', NULL, ?, ?)`,
      [title, slug, version, contentMarkdown, contentMarkdownZh, req.admin.id, req.admin.id]
    );
    const doc = await fetchDocById(result.insertId);
    res.ok(doc, 'created');
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') return res.fail('slug already exists');
    res.fail(e.message, 500);
  }
});

router.patch('/:id', async (req, res) => {
  const id = req.params.id;
  const title = req.body.title !== undefined ? String(req.body.title || '').trim() : undefined;
  const slug = req.body.slug !== undefined ? normalizeSlug(req.body.slug, title) : undefined;
  const version = req.body.version !== undefined ? String(req.body.version || '').trim() : undefined;
  const contentMarkdown = req.body.content_markdown !== undefined ? String(req.body.content_markdown || '') : undefined;
  const contentMarkdownZh = req.body.content_markdown_zh !== undefined ? String(req.body.content_markdown_zh || '') : undefined;
  const status = req.body.status !== undefined ? normalizeStatus(req.body.status) : undefined;

  if (title !== undefined && !title) return res.fail('title is required');
  if (slug !== undefined && !slug) return res.fail('slug is required');
  if (version !== undefined && !version) return res.fail('version is required');

  const updates = [];
  const params = [];

  if (title !== undefined) {
    updates.push('title = ?');
    params.push(title);
  }
  if (slug !== undefined) {
    updates.push('slug = ?');
    params.push(slug);
  }
  if (version !== undefined) {
    updates.push('version = ?');
    params.push(version);
  }
  if (contentMarkdown !== undefined) {
    updates.push('content_markdown = ?');
    params.push(contentMarkdown);
  }
  if (contentMarkdownZh !== undefined) {
    updates.push('content_markdown_zh = ?');
    params.push(contentMarkdownZh);
  }
  if (status !== undefined) {
    updates.push('status = ?');
    params.push(status);
  }

  updates.push('updated_by = ?');
  params.push(req.admin.id);
  updates.push('updated_at = NOW()');
  params.push(id);

  try {
    const [result] = await db.query(
      `UPDATE gateway_api_docs SET ${updates.join(', ')} WHERE id = ?`,
      params
    );
    if (!result.affectedRows) return res.fail('Not found', 404);
    const doc = await fetchDocById(id);
    res.ok(doc, 'updated');
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') return res.fail('slug already exists');
    res.fail(e.message, 500);
  }
});

router.post('/:id/publish', async (req, res) => {
  try {
    const [result] = await db.query(
      `UPDATE gateway_api_docs
       SET status = 'published',
           published_at = NOW(),
           updated_by = ?,
           updated_at = NOW()
       WHERE id = ?`,
      [req.admin.id, req.params.id]
    );
    if (!result.affectedRows) return res.fail('Not found', 404);
    const doc = await fetchDocById(req.params.id);
    res.ok(doc, 'published');
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
