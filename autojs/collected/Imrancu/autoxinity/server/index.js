import express from 'express';
import cors from 'cors';
import dotenv from 'dotenv';
import mongoose from 'mongoose';
import leadRoutes from './routes/leads.js';
import contactRoutes from './routes/contact.js';

dotenv.config();

const app = express();
const PORT = process.env.PORT || 5000;

// Middleware
app.use(cors());
app.use(express.json());

import { MongoMemoryServer } from 'mongodb-memory-server';

// MongoDB Connection
const MONGO_URI = process.env.MONGO_URI || 'mongodb://localhost:27017/autoxinity';

async function connectDB() {
  try {
    // Try to connect to real MongoDB (timeout after 2s to not block)
    await mongoose.connect(MONGO_URI, { serverSelectionTimeoutMS: 2000 });
    console.log('✅ MongoDB connected successfully');
  } catch (err) {
    console.warn('⚠️ Could not connect to MongoDB (is it running?). Falling back to in-memory database...');
    try {
      const mongoServer = await MongoMemoryServer.create();
      const memUri = mongoServer.getUri();
      await mongoose.connect(memUri);
      console.log('✅ In-Memory MongoDB started automatically for development.');
    } catch (memErr) {
      console.error('❌ Failed to start In-Memory MongoDB:', memErr);
    }
  }
}
connectDB();

// Routes
app.use('/api/leads', leadRoutes);
app.use('/api/contact', contactRoutes);

// Health check
app.get('/api/health', (req, res) => {
  res.json({ status: 'ok', timestamp: new Date().toISOString() });
});

if (process.env.NODE_ENV !== 'production') {
  app.listen(PORT, () => {
    console.log(`🚀 Server running on port ${PORT}`);
  });
}

export default app;
