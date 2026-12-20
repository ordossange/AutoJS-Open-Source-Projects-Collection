import { Router } from 'express';
import Lead from '../models/Lead.js';

const router = Router();

// POST /api/leads — Create a new lead (from website CTA / booking form)
router.post('/', async (req, res) => {
  try {
    const { name, email, phone, company, industry, service, message } = req.body;

    if (!name || !email) {
      return res.status(400).json({ error: 'Name and email are required' });
    }

    const lead = await Lead.create({
      name,
      email,
      phone,
      company,
      industry,
      service,
      message,
      source: 'website',
    });

    res.status(201).json({
      success: true,
      message: 'Lead captured successfully',
      data: lead,
    });
  } catch (error) {
    if (error.name === 'ValidationError') {
      const messages = Object.values(error.errors).map(e => e.message);
      return res.status(400).json({ error: messages.join(', ') });
    }
    console.error('Lead creation error:', error);
    res.status(500).json({ error: 'Internal server error' });
  }
});

// GET /api/leads — Get all leads (for admin/dashboard)
router.get('/', async (req, res) => {
  try {
    const { status, industry, page = 1, limit = 20 } = req.query;
    const filter = {};
    if (status) filter.status = status;
    if (industry) filter.industry = industry;

    const leads = await Lead.find(filter)
      .sort({ createdAt: -1 })
      .skip((page - 1) * limit)
      .limit(Number(limit));

    const total = await Lead.countDocuments(filter);

    res.json({
      success: true,
      data: leads,
      pagination: { total, page: Number(page), pages: Math.ceil(total / limit) },
    });
  } catch (error) {
    console.error('Lead fetch error:', error);
    res.status(500).json({ error: 'Internal server error' });
  }
});

// PATCH /api/leads/:id — Update lead status
router.patch('/:id', async (req, res) => {
  try {
    const lead = await Lead.findByIdAndUpdate(req.params.id, req.body, {
      new: true,
      runValidators: true,
    });
    if (!lead) return res.status(404).json({ error: 'Lead not found' });
    res.json({ success: true, data: lead });
  } catch (error) {
    console.error('Lead update error:', error);
    res.status(500).json({ error: 'Internal server error' });
  }
});

export default router;
