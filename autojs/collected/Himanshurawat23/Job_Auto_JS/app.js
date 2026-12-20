const express = require('express');
const path = require('path');
const fs = require('fs');
const multer = require('multer');
const cron = require('node-cron');
const logger = require('./utils/logger');
const config = require('./config/config');
const apiRoutes = require('./routes/api.js');

const app = express();

// Create necessary directories
const createDirectories = () => {
  const dirs = ['logs', 'screenshots', 'uploads'];
  dirs.forEach(dir => {
    if (!fs.existsSync(dir)) {
      fs.mkdirSync(dir, { recursive: true });
    }
  });
};

// Middleware
app.use(express.json());
app.use(express.urlencoded({ extended: true }));
app.use(express.static('public'));

// Configure multer for file uploads
const storage = multer.diskStorage({
  destination: (req, file, cb) => {
    cb(null, 'uploads/');
  },
  filename: (req, file, cb) => {
    cb(null, file.originalname);
  }
});

const upload = multer({ 
  storage: storage,
  fileFilter: (req, file, cb) => {
    if (file.mimetype === 'application/pdf') {
      cb(null, true);
    } else {
      cb(new Error('Only PDF files are allowed'), false);
    }
  }
});

// Routes
app.use('/api', apiRoutes);

// File upload endpoint
app.post('/upload/resume', upload.single('resume'), (req, res) => {
  try {
    if (!req.file) {
      return res.status(400).json({ success: false, message: 'No file uploaded' });
    }
    
    logger.info(`Resume uploaded: ${req.file.filename}`);
    res.json({ 
      success: true, 
      message: 'Resume uploaded successfully',
      filename: req.file.filename 
    });
  } catch (error) {
    logger.error('Error uploading resume:', error);
    res.status(500).json({ success: false, message: error.message });
  }
});

// Health check endpoint
app.get('/health', (req, res) => {
  res.json({ 
    status: 'ok', 
    timestamp: new Date().toISOString(),
    uptime: process.uptime()
  });
});

// Error handling middleware
app.use((error, req, res, next) => {
  logger.error('Express error:', error);
  res.status(500).json({ success: false, message: 'Internal server error' });
});

// Schedule automated job runs (optional)
// Run every day at 9 AM
cron.schedule('0 9 * * *', async () => {
  logger.info('Starting scheduled job automation...');
  
  try {
    const AutomationService = require('./services/automationService');
    const automationService = new AutomationService();
    
    const initialized = await automationService.initialize();
    if (initialized) {
      await automationService.startAutomation();
      await automationService.cleanup();
    }
  } catch (error) {
    logger.error('Error in scheduled automation:', error);
  }
});

// Start server
const startServer = async () => {
  try {
    createDirectories();
    
    app.listen(config.server.port, () => {
      logger.info(`Job Automation Server running on port ${config.server.port}`);
      logger.info(`Dashboard available at: http://localhost:${config.server.port}`);
      logger.info('Make sure to:');
      logger.info('1. Set your Indeed credentials in .env file');
      logger.info('2. Upload your resume via the dashboard');
      logger.info('3. Configure search parameters in .env file');
    });
  } catch (error) {
    logger.error('Failed to start server:', error);
    process.exit(1);
  }
};

// Graceful shutdown
process.on('SIGTERM', async () => {
  logger.info('SIGTERM received. Shutting down gracefully...');
  process.exit(0);
});

process.on('SIGINT', async () => {
  logger.info('SIGINT received. Shutting down gracefully...');
  process.exit(0);
});

startServer();
