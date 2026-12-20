const IndeedService = require('./indeedService');
const logger = require('../utils/logger');
const config = require('../config/config');

class AutomationService {
  constructor() {
    this.indeedService = new IndeedService();
    this.applicationCount = 0;
    this.dailyLimit = config.automation.maxApplicationsPerDay;
    this.isRunning = false;
  }

  async initialize() {
    try {
      await this.indeedService.initialize();
      const loginSuccess = await this.indeedService.login();
      
      if (!loginSuccess) {
        throw new Error('Failed to login to Indeed');
      }
      
      logger.info('Automation service initialized successfully');
      return true;
    } catch (error) {
      logger.error('Failed to initialize automation service:', error);
      return false;
    }
  }

  async startAutomation() {
    if (this.isRunning) {
      logger.warn('Automation is already running');
      return false;
    }

    this.isRunning = true;
    this.applicationCount = 0;
    
    logger.info('Starting job automation...');
    
    try {
      for (const keyword of config.search.keywords) {
        if (this.applicationCount >= this.dailyLimit) {
          logger.info(`Daily application limit reached (${this.dailyLimit})`);
          break;
        }
        
        const jobs = await this.indeedService.searchJobs(keyword, config.search.location);
        
        for (const job of jobs) {
          if (this.applicationCount >= this.dailyLimit) {
            break;
          }
          
          // Skip if already applied
          if (this.indeedService.appliedJobs.has(job.link)) {
            logger.info(`Skipping already applied job: ${job.title}`);
            continue;
          }
          
          const result = await this.indeedService.applyToJob(job);
          
          if (result.success) {
            this.applicationCount++;
            logger.info(`Application ${this.applicationCount}/${this.dailyLimit} completed`);
          }
          
          // Delay between applications
          await this.delay(config.automation.applicationDelay);
        }
      }
      
      logger.info(`Automation completed. Applied to ${this.applicationCount} jobs.`);
      return true;
    } catch (error) {
      logger.error('Error during automation:', error);
      return false;
    } finally {
      this.isRunning = false;
    }
  }

  async stopAutomation() {
    this.isRunning = false;
    logger.info('Automation stopped');
  }

  async getStats() {
    const indeedStats = await this.indeedService.getApplicationStats();
    return {
      ...indeedStats,
      dailyApplications: this.applicationCount,
      dailyLimit: this.dailyLimit,
      isRunning: this.isRunning
    };
  }

  delay(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
  }

  async cleanup() {
    try {
      await this.indeedService.close();
      logger.info('Automation service cleaned up');
    } catch (error) {
      logger.error('Error during cleanup:', error);
    }
  }
}

module.exports = AutomationService;
