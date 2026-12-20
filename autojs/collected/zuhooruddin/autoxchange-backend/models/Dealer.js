const mongoose = require('mongoose');

const dealerSchema = new mongoose.Schema({
  user: { type: mongoose.Schema.Types.ObjectId, ref: 'User', required: true, unique: true },
  businessName: { type: String, required: true, trim: true },
  slug: { type: String, unique: true },
  description: { type: String, maxlength: 1000 },
  logo: { type: String, default: '' },
  coverImage: { type: String, default: '' },
  phone: { type: String, required: true },
  whatsapp: { type: String },
  email: { type: String },
  website: { type: String },
  address: { type: String },
  city: { type: String, required: true },
  area: { type: String },
  dealerType: { type: String, enum: ['Car', 'Bike', 'Both', 'Parts'], default: 'Car' },
  specializations: [{ type: String }],
  socialLinks: {
    facebook: String,
    instagram: String,
    youtube: String,
  },
  isVerified: { type: Boolean, default: false },
  isActive: { type: Boolean, default: true },
  isFeatured: { type: Boolean, default: false },
  rating: { type: Number, default: 0, min: 0, max: 5 },
  totalReviews: { type: Number, default: 0 },
  totalListings: { type: Number, default: 0 },
  workingHours: {
    open: { type: String, default: '9:00 AM' },
    close: { type: String, default: '6:00 PM' },
    days: { type: String, default: 'Mon - Sat' }
  },
  joinedPlan: { type: String, enum: ['free', 'basic', 'pro', 'enterprise'], default: 'free' },
}, { timestamps: true });

module.exports = mongoose.model('Dealer', dealerSchema);
