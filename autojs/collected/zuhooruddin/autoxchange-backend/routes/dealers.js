const express = require('express');
const router = express.Router();
const Dealer = require('../models/Dealer');
const { protect, authorize } = require('../middleware/auth');

router.get('/', async (req, res) => {
  try {
    const { city, dealerType, featured, page = 1, limit = 12 } = req.query;
    const query = { isActive: true };
    if (city) query.city = new RegExp(city, 'i');
    if (dealerType) query.dealerType = dealerType;
    if (featured === 'true') query.isFeatured = true;
    const skip = (Number(page) - 1) * Number(limit);
    const total = await Dealer.countDocuments(query);
    const dealers = await Dealer.find(query).populate('user', 'name email').sort('-isFeatured -createdAt').skip(skip).limit(Number(limit));
    res.json({ success: true, total, pages: Math.ceil(total / Number(limit)), dealers });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.get('/my', protect, async (req, res) => {
  try {
    const dealer = await Dealer.findOne({ user: req.user.id });
    if (!dealer) return res.status(404).json({ success: false, message: 'No dealer profile found' });
    res.json({ success: true, dealer });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.get('/:id', async (req, res) => {
  try {
    const dealer = await Dealer.findById(req.params.id).populate('user', 'name email avatar');
    if (!dealer) return res.status(404).json({ success: false, message: 'Dealer not found' });
    res.json({ success: true, dealer });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.post('/', protect, async (req, res) => {
  try {
    const exists = await Dealer.findOne({ user: req.user.id });
    if (exists) return res.status(400).json({ success: false, message: 'Dealer profile already exists' });
    req.body.user = req.user.id;
    const slugify = require('slugify');
    req.body.slug = slugify(req.body.businessName, { lower: true, strict: true }) + '-' + Date.now();
    const dealer = await Dealer.create(req.body);
    const User = require('../models/User');
    await User.findByIdAndUpdate(req.user.id, { role: 'dealer' });
    res.status(201).json({ success: true, dealer });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

router.put('/:id', protect, async (req, res) => {
  try {
    let dealer = await Dealer.findById(req.params.id);
    if (!dealer) return res.status(404).json({ success: false, message: 'Dealer not found' });
    if (dealer.user.toString() !== req.user.id && req.user.role !== 'admin') {
      return res.status(403).json({ success: false, message: 'Not authorized' });
    }
    dealer = await Dealer.findByIdAndUpdate(req.params.id, req.body, { new: true, runValidators: true });
    res.json({ success: true, dealer });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

module.exports = router;
