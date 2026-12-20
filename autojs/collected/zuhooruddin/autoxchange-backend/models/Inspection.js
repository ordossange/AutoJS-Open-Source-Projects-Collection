const mongoose = require('mongoose');

const inspectionSchema = new mongoose.Schema({
  customerName: { type: String, required: true, trim: true },
  customerEmail: { type: String, required: true },
  customerPhone: { type: String, required: true },
  vehicleType: { type: String, enum: ['Car', 'Bike'], required: true },
  vehicleMake: { type: String, required: true },
  vehicleModel: { type: String, required: true },
  vehicleYear: { type: Number, required: true },
  city: { type: String, required: true },
  address: { type: String },
  preferredDate: { type: Date, required: true },
  preferredTime: { type: String },
  inspectionType: { type: String, enum: ['Basic', 'Standard', 'Comprehensive'], default: 'Standard' },
  notes: { type: String, maxlength: 500 },
  status: { type: String, enum: ['pending', 'confirmed', 'in_progress', 'completed', 'cancelled'], default: 'pending' },
  inspector: { type: mongoose.Schema.Types.ObjectId, ref: 'User' },
  report: {
    overallScore: Number,
    engineScore: Number,
    bodyScore: Number,
    interiorScore: Number,
    tyresTool: Number,
    electricalScore: Number,
    summary: String,
    issues: [{ area: String, severity: String, description: String }],
    recommendation: { type: String, enum: ['Buy', 'Negotiate', 'Avoid'] }
  },
  price: { type: Number, default: 0 },
  isPaid: { type: Boolean, default: false },
  user: { type: mongoose.Schema.Types.ObjectId, ref: 'User' },
}, { timestamps: true });

module.exports = mongoose.model('Inspection', inspectionSchema);
