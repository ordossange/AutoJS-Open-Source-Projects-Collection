const express = require('express');
const router = express.Router();
const Car = require('../models/Car');
const { protect, authorize } = require('../middleware/auth');

// GET all cars with filters
router.get('/', async (req, res) => {
  try {
    const { make, model, year, minPrice, maxPrice, city, fuelType, transmission, condition, bodyType, page = 1, limit = 12, sort = '-createdAt', featured } = req.query;
    const query = { isActive: true, status: 'available' };
    if (make) query.make = new RegExp(make, 'i');
    if (model) query.model = new RegExp(model, 'i');
    if (year) query.year = Number(year);
    if (city) query['location.city'] = new RegExp(city, 'i');
    if (fuelType) query.fuelType = fuelType;
    if (transmission) query.transmission = transmission;
    if (condition) query.condition = condition;
    if (bodyType) query.bodyType = bodyType;
    if (featured === 'true') query.isFeatured = true;
    if (minPrice || maxPrice) {
      query.price = {};
      if (minPrice) query.price.$gte = Number(minPrice);
      if (maxPrice) query.price.$lte = Number(maxPrice);
    }
    const skip = (Number(page) - 1) * Number(limit);
    const total = await Car.countDocuments(query);
    const cars = await Car.find(query).populate('seller', 'name phone city avatar').sort(sort).skip(skip).limit(Number(limit));
    res.json({ success: true, count: cars.length, total, pages: Math.ceil(total / Number(limit)), currentPage: Number(page), cars });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

// GET single car
router.get('/:id', async (req, res) => {
  try {
    const car = await Car.findByIdAndUpdate(req.params.id, { $inc: { views: 1 } }, { new: true }).populate('seller', 'name phone city avatar email').populate('dealer');
    if (!car) return res.status(404).json({ success: false, message: 'Car not found' });
    res.json({ success: true, car });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

// POST create car
router.post('/', protect, async (req, res) => {
  try {
    req.body.seller = req.user.id;
    const car = await Car.create(req.body);
    res.status(201).json({ success: true, car });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

// PUT update car
router.put('/:id', protect, async (req, res) => {
  try {
    let car = await Car.findById(req.params.id);
    if (!car) return res.status(404).json({ success: false, message: 'Car not found' });
    if (car.seller.toString() !== req.user.id && req.user.role !== 'admin') {
      return res.status(403).json({ success: false, message: 'Not authorized' });
    }
    car = await Car.findByIdAndUpdate(req.params.id, req.body, { new: true, runValidators: true });
    res.json({ success: true, car });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

// DELETE car
router.delete('/:id', protect, async (req, res) => {
  try {
    const car = await Car.findById(req.params.id);
    if (!car) return res.status(404).json({ success: false, message: 'Car not found' });
    if (car.seller.toString() !== req.user.id && req.user.role !== 'admin') {
      return res.status(403).json({ success: false, message: 'Not authorized' });
    }
    await car.deleteOne();
    res.json({ success: true, message: 'Car listing deleted' });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

// GET makes list
router.get('/meta/makes', async (req, res) => {
  try {
    const makes = await Car.distinct('make', { isActive: true });
    res.json({ success: true, makes: makes.sort() });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

// GET featured cars
router.get('/featured/list', async (req, res) => {
  try {
    const cars = await Car.find({ isActive: true, isFeatured: true, status: 'available' }).populate('seller', 'name phone').limit(8).sort('-createdAt');
    res.json({ success: true, cars });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

// GET my listings
router.get('/my/listings', protect, async (req, res) => {
  try {
    const cars = await Car.find({ seller: req.user.id }).sort('-createdAt');
    res.json({ success: true, cars });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

module.exports = router;
