import { Router } from 'express';
import Contact from '../models/Contact.js';

const router = Router();

// POST /api/contact — Submit contact form
router.post('/', async (req, res) => {
  try {
    const { name, email, subject, message } = req.body;

    if (!name || !email || !message) {
      return res.status(400).json({ error: 'Name, email, and message are required' });
    }

    const contact = await Contact.create({ name, email, subject, message });

    res.status(201).json({
      success: true,
      message: 'Message sent successfully. We\'ll get back to you soon!',
      data: contact,
    });
  } catch (error) {
    if (error.name === 'ValidationError') {
      const messages = Object.values(error.errors).map(e => e.message);
      return res.status(400).json({ error: messages.join(', ') });
    }
    console.error('Contact form error:', error);
    res.status(500).json({ error: 'Internal server error' });
  }
});

// GET /api/contact — Get all messages (for admin)
router.get('/', async (req, res) => {
  try {
    const messages = await Contact.find().sort({ createdAt: -1 });
    res.json({ success: true, data: messages });
  } catch (error) {
    console.error('Contact fetch error:', error);
    res.status(500).json({ error: 'Internal server error' });
  }
});

export default router;
