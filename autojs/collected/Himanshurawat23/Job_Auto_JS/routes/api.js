const express = require('express');
const router = express.Router();
const AutomationService = require('../services/automationService');
const logger = require('../utils/logger');

let automationService = null;

// Initialize automation service
router.get('/initialize', async (req, res) => {
  try {
    automationService = new AutomationService();
    const success = await automationService.initialize();
    
    if (success) {
      res.json({ success: true, message: 'Automation service initialized successfully' });
    } else {
      res.status(500).json({ success: false, message: 'Failed to initialize automation service' });
    }
  } catch (error) {
    logger.error('Error initializing automation service:', error);
    res.status(500).json({ success: false, message: error.message });
  }
});

// Start automation
router.post('/start', async (req, res) => {
  try {
    if (!automationService) {
      return res.status(400).json({ success: false, message: 'Automation service not initialized' });
    }
    
    const success = await automationService.startAutomation();
    
    if (success) {
      res.json({ success: true, message: 'Automation started successfully' });
    } else {
      res.status(500).json({ success: false, message: 'Failed to start automation' });
    }
  } catch (error) {
    logger.error('Error starting automation:', error);
    res.status(500).json({ success: false, message: error.message });
  }
});

// Stop automation
router.post('/stop', async (req, res) => {
  try {
    if (!automationService) {
      return res.status(400).json({ success: false, message: 'Automation service not initialized' });
    }
    
    await automationService.stopAutomation();
    res.json({ success: true, message: 'Automation stopped successfully' });
  } catch (error) {
    logger.error('Error stopping automation:', error);
    res.status(500).json({ success: false, message: error.message });
  }
});

// Get automation stats
router.get('/stats', async (req, res) => {
  try {
    if (!automationService) {
      return res.status(400).json({ success: false, message: 'Automation service not initialized' });
    }
    
    const stats = await automationService.getStats();
    res.json({ success: true, stats });
  } catch (error) {
    logger.error('Error getting stats:', error);
    res.status(500).json({ success: false, message: error.message });
  }
});

module.exports = router;

