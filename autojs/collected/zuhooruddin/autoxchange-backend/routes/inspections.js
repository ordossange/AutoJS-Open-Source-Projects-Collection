const express = require('express');
const router = express.Router();
const Inspection = require('../models/Inspection');
const { protect, authorize } = require('../middleware/auth');

router.post('/', async (req, res) => {
  try {
    if (req.user) req.body.user = req.user.id;
    const inspection = await Inspection.create(req.body);
    res.status(201).json({ success: true, inspection, message: 'Inspection booked successfully! We will contact you shortly.' });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

router.get('/my', protect, async (req, res) => {
  try {
    const inspections = await Inspection.find({ user: req.user.id }).sort('-createdAt');
    res.json({ success: true, inspections });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.get('/', protect, authorize('admin'), async (req, res) => {
  try {
    const { status, page = 1, limit = 20 } = req.query;
    const query = {};
    if (status) query.status = status;
    const skip = (Number(page) - 1) * Number(limit);
    const total = await Inspection.countDocuments(query);
    const inspections = await Inspection.find(query).populate('user', 'name email').populate('inspector', 'name').sort('-createdAt').skip(skip).limit(Number(limit));
    res.json({ success: true, total, pages: Math.ceil(total / Number(limit)), inspections });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.get('/:id', protect, async (req, res) => {
  try {
    const inspection = await Inspection.findById(req.params.id).populate('user', 'name email phone').populate('inspector', 'name');
    if (!inspection) return res.status(404).json({ success: false, message: 'Inspection not found' });
    if (inspection.user?.toString() !== req.user.id && req.user.role !== 'admin') {
      return res.status(403).json({ success: false, message: 'Not authorized' });
    }
    res.json({ success: true, inspection });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.put('/:id', protect, authorize('admin'), async (req, res) => {
  try {
    const inspection = await Inspection.findByIdAndUpdate(req.params.id, req.body, { new: true, runValidators: true });
    if (!inspection) return res.status(404).json({ success: false, message: 'Inspection not found' });
    res.json({ success: true, inspection });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

module.exports = router;
