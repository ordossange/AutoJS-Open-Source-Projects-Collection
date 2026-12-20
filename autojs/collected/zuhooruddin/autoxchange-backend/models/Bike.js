const mongoose = require('mongoose');

const bikeSchema = new mongoose.Schema({
  title: { type: String, required: true, trim: true },
  make: { type: String, required: true, trim: true },
  model: { type: String, required: true, trim: true },
  year: { type: Number, required: true },
  price: { type: Number, required: true, min: 0 },
  mileage: { type: Number, default: 0 },
  engineCC: { type: Number },
  fuelType: { type: String, enum: ['Petrol', 'Electric', 'Hybrid'], default: 'Petrol' },
  condition: { type: String, enum: ['New', 'Used'], default: 'Used' },
  color: { type: String },
  bikeType: { type: String, enum: ['Standard', 'Sports', 'Cruiser', 'Dirt', 'Scooter', 'Electric'], default: 'Standard' },
  description: { type: String, maxlength: 2000 },
  features: [{ type: String }],
  images: [{ type: String }],
  thumbnail: { type: String, default: '' },
  seller: { type: mongoose.Schema.Types.ObjectId, ref: 'User', required: true },
  location: { city: String, area: String },
  registeredCity: { type: String },
  isVerified: { type: Boolean, default: false },
  isFeatured: { type: Boolean, default: false },
  isActive: { type: Boolean, default: true },
  status: { type: String, enum: ['available', 'sold', 'pending', 'draft'], default: 'available' },
  views: { type: Number, default: 0 },
}, { timestamps: true });

module.exports = mongoose.model('Bike', bikeSchema);
