const mongoose = require('mongoose');

const carSchema = new mongoose.Schema({
  title: { type: String, required: true, trim: true },
  make: { type: String, required: true, trim: true },
  model: { type: String, required: true, trim: true },
  year: { type: Number, required: true, min: 1970, max: new Date().getFullYear() + 1 },
  price: { type: Number, required: true, min: 0 },
  mileage: { type: Number, default: 0 },
  fuelType: { type: String, enum: ['Petrol', 'Diesel', 'Hybrid', 'Electric', 'CNG', 'LPG'], required: true },
  transmission: { type: String, enum: ['Automatic', 'Manual', 'CVT', 'Semi-Auto'], required: true },
  bodyType: { type: String, enum: ['Sedan', 'SUV', 'Hatchback', 'Coupe', 'Wagon', 'Pickup', 'Van', 'Minivan'], default: 'Sedan' },
  color: { type: String, trim: true },
  engineCC: { type: Number },
  condition: { type: String, enum: ['New', 'Used', 'Certified Pre-Owned'], default: 'Used' },
  registeredCity: { type: String, trim: true },
  registrationYear: { type: Number },
  description: { type: String, maxlength: 2000 },
  features: [{ type: String }],
  images: [{ type: String }],
  thumbnail: { type: String, default: '' },
  seller: { type: mongoose.Schema.Types.ObjectId, ref: 'User', required: true },
  dealer: { type: mongoose.Schema.Types.ObjectId, ref: 'Dealer' },
  location: {
    city: { type: String },
    area: { type: String },
  },
  isVerified: { type: Boolean, default: false },
  isFeatured: { type: Boolean, default: false },
  isActive: { type: Boolean, default: true },
  status: { type: String, enum: ['available', 'sold', 'pending', 'draft'], default: 'available' },
  views: { type: Number, default: 0 },
  listingType: { type: String, enum: ['regular', 'premium', 'featured'], default: 'regular' },
}, { timestamps: true });

carSchema.index({ make: 1, model: 1, year: 1 });
carSchema.index({ price: 1 });
carSchema.index({ 'location.city': 1 });
carSchema.index({ isActive: 1, status: 1 });

module.exports = mongoose.model('Car', carSchema);
