const express = require('express');
const router = express.Router();
const User = require('../models/User');
const Car = require('../models/Car');
const Bike = require('../models/Bike');
const AutoPart = require('../models/AutoPart');
const Blog = require('../models/Blog');
const Inspection = require('../models/Inspection');
const Dealer = require('../models/Dealer');
const { protect, authorize } = require('../middleware/auth');

// All admin routes require auth + admin role
router.use(protect, authorize('admin'));

// Dashboard Stats
router.get('/stats', async (req, res) => {
  try {
    const [
      totalUsers, totalCars, totalBikes, totalParts,
      totalBlogs, totalInspections, totalDealers,
      newUsersToday, pendingInspections, featuredCars
    ] = await Promise.all([
      User.countDocuments(),
      Car.countDocuments({ isActive: true }),
      Bike.countDocuments({ isActive: true }),
      AutoPart.countDocuments({ isActive: true }),
      Blog.countDocuments({ isPublished: true }),
      Inspection.countDocuments(),
      Dealer.countDocuments({ isActive: true }),
      User.countDocuments({ createdAt: { $gte: new Date(new Date().setHours(0,0,0,0)) } }),
      Inspection.countDocuments({ status: 'pending' }),
      Car.countDocuments({ isFeatured: true, isActive: true }),
    ]);

    // Monthly listings for chart (last 6 months)
    const sixMonthsAgo = new Date();
    sixMonthsAgo.setMonth(sixMonthsAgo.getMonth() - 6);
    const monthlyListings = await Car.aggregate([
      { $match: { createdAt: { $gte: sixMonthsAgo } } },
      { $group: { _id: { year: { $year: '$createdAt' }, month: { $month: '$createdAt' } }, count: { $sum: 1 } } },
      { $sort: { '_id.year': 1, '_id.month': 1 } }
    ]);

    res.json({
      success: true,
      stats: {
        totalUsers, totalCars, totalBikes, totalParts,
        totalBlogs, totalInspections, totalDealers,
        newUsersToday, pendingInspections, featuredCars,
        totalListings: totalCars + totalBikes + totalParts,
        monthlyListings
      }
    });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

// Users management
router.get('/users', async (req, res) => {
  try {
    const { role, page = 1, limit = 20, search } = req.query;
    const query = {};
    if (role) query.role = role;
    if (search) query.$or = [{ name: new RegExp(search, 'i') }, { email: new RegExp(search, 'i') }];
    const skip = (Number(page) - 1) * Number(limit);
    const total = await User.countDocuments(query);
    const users = await User.find(query).sort('-createdAt').skip(skip).limit(Number(limit));
    res.json({ success: true, total, pages: Math.ceil(total / Number(limit)), users });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.put('/users/:id', async (req, res) => {
  try {
    const user = await User.findByIdAndUpdate(req.params.id, req.body, { new: true, runValidators: true });
    if (!user) return res.status(404).json({ success: false, message: 'User not found' });
    res.json({ success: true, user });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

router.delete('/users/:id', async (req, res) => {
  try {
    await User.findByIdAndDelete(req.params.id);
    res.json({ success: true, message: 'User deleted' });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

// Car listings management
router.get('/cars', async (req, res) => {
  try {
    const { status, page = 1, limit = 20, search } = req.query;
    const query = {};
    if (status) query.status = status;
    if (search) query.$or = [{ title: new RegExp(search, 'i') }, { make: new RegExp(search, 'i') }];
    const skip = (Number(page) - 1) * Number(limit);
    const total = await Car.countDocuments(query);
    const cars = await Car.find(query).populate('seller', 'name email').sort('-createdAt').skip(skip).limit(Number(limit));
    res.json({ success: true, total, pages: Math.ceil(total / Number(limit)), cars });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.put('/cars/:id', async (req, res) => {
  try {
    const car = await Car.findByIdAndUpdate(req.params.id, req.body, { new: true });
    res.json({ success: true, car });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

router.delete('/cars/:id', async (req, res) => {
  try {
    await Car.findByIdAndDelete(req.params.id);
    res.json({ success: true, message: 'Car deleted' });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

// Bikes management
router.get('/bikes', async (req, res) => {
  try {
    const { page = 1, limit = 20 } = req.query;
    const skip = (Number(page) - 1) * Number(limit);
    const total = await Bike.countDocuments();
    const bikes = await Bike.find().populate('seller', 'name email').sort('-createdAt').skip(skip).limit(Number(limit));
    res.json({ success: true, total, pages: Math.ceil(total / Number(limit)), bikes });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.put('/bikes/:id', async (req, res) => {
  try {
    const bike = await Bike.findByIdAndUpdate(req.params.id, req.body, { new: true });
    res.json({ success: true, bike });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

router.delete('/bikes/:id', async (req, res) => {
  try {
    await Bike.findByIdAndDelete(req.params.id);
    res.json({ success: true, message: 'Bike deleted' });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

// Dealers management
router.get('/dealers', async (req, res) => {
  try {
    const { page = 1, limit = 20, verified } = req.query;
    const query = {};
    if (verified !== undefined) query.isVerified = verified === 'true';
    const skip = (Number(page) - 1) * Number(limit);
    const total = await Dealer.countDocuments(query);
    const dealers = await Dealer.find(query).populate('user', 'name email').sort('-createdAt').skip(skip).limit(Number(limit));
    res.json({ success: true, total, pages: Math.ceil(total / Number(limit)), dealers });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

router.put('/dealers/:id', async (req, res) => {
  try {
    const dealer = await Dealer.findByIdAndUpdate(req.params.id, req.body, { new: true });
    res.json({ success: true, dealer });
  } catch (err) {
    res.status(400).json({ success: false, message: err.message });
  }
});

// All blogs (including unpublished)
router.get('/blogs', async (req, res) => {
  try {
    const { page = 1, limit = 20 } = req.query;
    const skip = (Number(page) - 1) * Number(limit);
    const total = await Blog.countDocuments();
    const blogs = await Blog.find().populate('author', 'name').sort('-createdAt').skip(skip).limit(Number(limit));
    res.json({ success: true, total, pages: Math.ceil(total / Number(limit)), blogs });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

// All inspections
router.get('/inspections', async (req, res) => {
  try {
    const { status, page = 1, limit = 20 } = req.query;
    const query = {};
    if (status) query.status = status;
    const skip = (Number(page) - 1) * Number(limit);
    const total = await Inspection.countDocuments(query);
    const inspections = await Inspection.find(query).populate('user', 'name email').sort('-createdAt').skip(skip).limit(Number(limit));
    res.json({ success: true, total, pages: Math.ceil(total / Number(limit)), inspections });
  } catch (err) {
    res.status(500).json({ success: false, message: err.message });
  }
});

module.exports = router;
