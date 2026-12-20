const express = require('express');
const router = express.Router();
const AutoPart = require('../models/AutoPart');
const { protect } = require('../middleware/auth');

router.get('/', async (req, res) => {
  try {
    const { category, condition, city, minPrice, maxPrice, page = 1, limit = 12, sort = '-createdAt', featured } = req.query;
    const query = { isActive: true };
    if (category) query.category = category;
    if (condition) query.condition = condition;
    if (city) query['location.city'] = new RegExp(city, 'i');
    if (featured === 'true') query.isFeatured = true;
    if (minPrice || maxPrice) {
      query.price = {};
      if (minPrice) query.price.$gte = Number(minPrice);
      if (maxPrice) query.price.$lte = Number(maxPrice);
    }
    const skip = (Number(page) - 1) * Number(limit);
    const total = await AutoPart.countDocuments(query);
    const parts = await AutoPart.find(query).populate('seller', 'name phone city').sort(sort).skip(skip).limit(Number(limit));
    res.json({ success: true, count: parts.length, total, pages: Math.ceil(total / Number(limit)), currentPage: Number(page), parts });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.get('/:id', async (req, res) => {
  try {
    const part = await AutoPart.findByIdAndUpdate(req.params.id, { $inc: { views: 1 } }, { new: true }).populate('seller', 'name phone city avatar email');
    if (!part) return res.status(404).json({ success: false, message: 'Part not found' });
    res.json({ success: true, part });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.post('/', protect, async (req, res) => {
  try {
    req.body.seller = req.user.id;
    const part = await AutoPart.create(req.body);
    res.status(201).json({ success: true, part });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

router.put('/:id', protect, async (req, res) => {
  try {
    let part = await AutoPart.findById(req.params.id);
    if (!part) return res.status(404).json({ success: false, message: 'Part not found' });
    if (part.seller.toString() !== req.user.id && req.user.role !== 'admin') {
      return res.status(403).json({ success: false, message: 'Not authorized' });
    }
    part = await AutoPart.findByIdAndUpdate(req.params.id, req.body, { new: true });
    res.json({ success: true, part });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

router.delete('/:id', protect, async (req, res) => {
  try {
    const part = await AutoPart.findById(req.params.id);
    if (!part) return res.status(404).json({ success: false, message: 'Part not found' });
    if (part.seller.toString() !== req.user.id && req.user.role !== 'admin') {
      return res.status(403).json({ success: false, message: 'Not authorized' });
    }
    await part.deleteOne();
    res.json({ success: true, message: 'Part listing deleted' });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

module.exports = router;
