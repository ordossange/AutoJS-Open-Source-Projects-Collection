const mongoose = require('mongoose');

const autoPartSchema = new mongoose.Schema({
  title: { type: String, required: true, trim: true },
  category: { type: String, required: true, enum: ['Engine', 'Suspension', 'Brakes', 'Electrical', 'Body', 'Interior', 'Tyres & Wheels', 'Exhaust', 'Cooling', 'Transmission', 'Accessories', 'Other'] },
  brand: { type: String, trim: true },
  compatibleWith: [{ make: String, model: String, yearFrom: Number, yearTo: Number }],
  condition: { type: String, enum: ['New', 'Used', 'Refurbished'], default: 'Used' },
  price: { type: Number, required: true, min: 0 },
  quantity: { type: Number, default: 1, min: 0 },
  description: { type: String, maxlength: 1000 },
  images: [{ type: String }],
  thumbnail: { type: String, default: '' },
  seller: { type: mongoose.Schema.Types.ObjectId, ref: 'User', required: true },
  location: { city: String, area: String },
  isActive: { type: Boolean, default: true },
  isFeatured: { type: Boolean, default: false },
  views: { type: Number, default: 0 },
}, { timestamps: true });

module.exports = mongoose.model('AutoPart', autoPartSchema);
