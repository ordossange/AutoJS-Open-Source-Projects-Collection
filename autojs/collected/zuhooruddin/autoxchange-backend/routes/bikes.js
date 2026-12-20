const express = require('express');
const router = express.Router();
const Bike = require('../models/Bike');
const { protect } = require('../middleware/auth');

router.get('/', async (req, res) => {
  try {
    const { make, model, year, minPrice, maxPrice, city, condition, bikeType, page = 1, limit = 12, sort = '-createdAt', featured } = req.query;
    const query = { isActive: true, status: 'available' };
    if (make) query.make = new RegExp(make, 'i');
    if (model) query.model = new RegExp(model, 'i');
    if (year) query.year = Number(year);
    if (city) query['location.city'] = new RegExp(city, 'i');
    if (condition) query.condition = condition;
    if (bikeType) query.bikeType = bikeType;
    if (featured === 'true') query.isFeatured = true;
    if (minPrice || maxPrice) {
      query.price = {};
      if (minPrice) query.price.$gte = Number(minPrice);
      if (maxPrice) query.price.$lte = Number(maxPrice);
    }
    const skip = (Number(page) - 1) * Number(limit);
    const total = await Bike.countDocuments(query);
    const bikes = await Bike.find(query).populate('seller', 'name phone city avatar').sort(sort).skip(skip).limit(Number(limit));
    res.json({ success: true, count: bikes.length, total, pages: Math.ceil(total / Number(limit)), currentPage: Number(page), bikes });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.get('/featured/list', async (req, res) => {
  try {
    const bikes = await Bike.find({ isActive: true, isFeatured: true, status: 'available' }).populate('seller', 'name phone').limit(8).sort('-createdAt');
    res.json({ success: true, bikes });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.get('/my/listings', protect, async (req, res) => {
  try {
    const bikes = await Bike.find({ seller: req.user.id }).sort('-createdAt');
    res.json({ success: true, bikes });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.get('/:id', async (req, res) => {
  try {
    const bike = await Bike.findByIdAndUpdate(req.params.id, { $inc: { views: 1 } }, { new: true }).populate('seller', 'name phone city avatar email');
    if (!bike) return res.status(404).json({ success: false, message: 'Bike not found' });
    res.json({ success: true, bike });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.post('/', protect, async (req, res) => {
  try {
    req.body.seller = req.user.id;
    const bike = await Bike.create(req.body);
    res.status(201).json({ success: true, bike });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

router.put('/:id', protect, async (req, res) => {
  try {
    let bike = await Bike.findById(req.params.id);
    if (!bike) return res.status(404).json({ success: false, message: 'Bike not found' });
    if (bike.seller.toString() !== req.user.id && req.user.role !== 'admin') {
      return res.status(403).json({ success: false, message: 'Not authorized' });
    }
    bike = await Bike.findByIdAndUpdate(req.params.id, req.body, { new: true, runValidators: true });
    res.json({ success: true, bike });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

router.delete('/:id', protect, async (req, res) => {
  try {
    const bike = await Bike.findById(req.params.id);
    if (!bike) return res.status(404).json({ success: false, message: 'Bike not found' });
    if (bike.seller.toString() !== req.user.id && req.user.role !== 'admin') {
      return res.status(403).json({ success: false, message: 'Not authorized' });
    }
    await bike.deleteOne();
    res.json({ success: true, message: 'Bike listing deleted' });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

module.exports = router;
