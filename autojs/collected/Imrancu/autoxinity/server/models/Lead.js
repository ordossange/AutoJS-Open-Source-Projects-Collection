import mongoose from 'mongoose';

const leadSchema = new mongoose.Schema({
  name: {
    type: String,
    required: [true, 'Name is required'],
    trim: true,
  },
  email: {
    type: String,
    required: [true, 'Email is required'],
    trim: true,
    lowercase: true,
    match: [/^\S+@\S+\.\S+$/, 'Please provide a valid email'],
  },
  phone: {
    type: String,
    trim: true,
  },
  company: {
    type: String,
    trim: true,
  },
  industry: {
    type: String,
    enum: ['home-services', 'dental', 'legal', 'agency', 'other'],
    default: 'other',
  },
  service: {
    type: String,
    enum: ['ai-automation', 'ghl-crm', 'lead-generation', 'all'],
    default: 'all',
  },
  message: {
    type: String,
    trim: true,
  },
  source: {
    type: String,
    default: 'website',
  },
  status: {
    type: String,
    enum: ['new', 'contacted', 'qualified', 'converted', 'lost'],
    default: 'new',
  },
}, {
  timestamps: true,
});

export default mongoose.model('Lead', leadSchema);
