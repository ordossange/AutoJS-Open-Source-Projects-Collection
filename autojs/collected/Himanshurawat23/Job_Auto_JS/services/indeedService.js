const BrowserService = require('./browserService');
const logger = require('../utils/logger');
const config = require('../config/config');

class IndeedService extends BrowserService {
  constructor() {
    super();
    this.isLoggedIn = false;
    this.appliedJobs = new Set();
  }

  async login() {
    try {
      logger.info('Attempting to log in to Indeed...');
      
      await this.navigateTo(`${config.indeed.baseUrl}/account/login`);
      
      // Wait for login form
      if (await this.waitForSelector('#ifl-InputFormField-3')) {
        await this.typeText('#ifl-InputFormField-3', config.indeed.email);
        await this.typeText('#ifl-InputFormField-4', config.indeed.password);
        await this.clickElement('button[type="submit"]');
        
        // Wait for redirect after login
        await this.page.waitForTimeout(3000);
        
        // Check if login was successful
        const currentUrl = this.page.url();
        if (currentUrl.includes('account') || currentUrl.includes('dashboard')) {
          this.isLoggedIn = true;
          logger.info('Successfully logged in to Indeed');
          return true;
        }
      }
      
      logger.error('Failed to log in to Indeed');
      return false;
    } catch (error) {
      logger.error('Login error:', error);
      return false;
    }
  }

  async searchJobs(keyword, location) {
    try {
      logger.info(`Searching for jobs: ${keyword} in ${location}`);
      
      const searchUrl = `${config.indeed.baseUrl}/jobs?q=${encodeURIComponent(keyword)}&l=${encodeURIComponent(location)}`;
      await this.navigateTo(searchUrl);
      
      // Wait for job results
      await this.waitForSelector('[data-testid="job-title"]', 10000);
      
      const jobs = await this.page.evaluate(() => {
        const jobElements = document.querySelectorAll('[data-testid="slider_item"]');
        const jobList = [];
        
        jobElements.forEach((job, index) => {
          try {
            const titleElement = job.querySelector('[data-testid="job-title"] span');
            const companyElement = job.querySelector('[data-testid="company-name"]');
            const locationElement = job.querySelector('[data-testid="job-location"]');
            const salaryElement = job.querySelector('[data-testid="salary-snippet"]');
            const linkElement = job.querySelector('[data-testid="job-title"] a');
            
            if (titleElement && companyElement && linkElement) {
              jobList.push({
                id: index,
                title: titleElement.textContent.trim(),
                company: companyElement.textContent.trim(),
                location: locationElement ? locationElement.textContent.trim() : '',
                salary: salaryElement ? salaryElement.textContent.trim() : '',
                link: linkElement.href,
                applied: false
              });
            }
          } catch (e) {
            console.log('Error parsing job element:', e);
          }
        });
        
        return jobList;
      });
      
      logger.info(`Found ${jobs.length} jobs for keyword: ${keyword}`);
      return jobs;
    } catch (error) {
      logger.error(`Error searching jobs for ${keyword}:`, error);
      return [];
    }
  }

  async applyToJob(job) {
    try {
      logger.info(`Applying to job: ${job.title} at ${job.company}`);
      
      // Navigate to job page
      await this.navigateTo(job.link);
      await this.page.waitForTimeout(2000);
      
      // Look for apply button
      const applyButton = await this.page.$('[data-testid="apply-button-container"] button, .ia-IndeedApplyButton-button, .jobsearch-IndeedApplyButton-button');
      
      if (!applyButton) {
        logger.warn(`No apply button found for job: ${job.title}`);
        return { success: false, reason: 'No apply button found' };
      }
      
      await applyButton.click();
      await this.page.waitForTimeout(3000);
      
      // Handle Indeed Apply flow
      const result = await this.handleIndeedApplyFlow(job);
      
      if (result.success) {
        this.appliedJobs.add(job.link);
        logger.info(`Successfully applied to: ${job.title} at ${job.company}`);
      } else {
        logger.warn(`Failed to apply to: ${job.title} - ${result.reason}`);
      }
      
      return result;
    } catch (error) {
      logger.error(`Error applying to job ${job.title}:`, error);
      return { success: false, reason: error.message };
    }
  }

  async handleIndeedApplyFlow(job) {
    try {
      // Wait for apply form to load
      await this.page.waitForTimeout(2000);
      
      // Check if it's an external application
      const externalApply = await this.page.$('.ia-ExternalApply-button, .external-apply-button');
      if (externalApply) {
        return { success: false, reason: 'External application required' };
      }
      
      // Handle contact information
      await this.fillContactInformation();
      
      // Handle resume upload
      await this.handleResumeUpload();
      
      // Handle cover letter
      await this.handleCoverLetter(job);
      
      // Handle additional questions
      await this.handleAdditionalQuestions();
      
      // Submit application
      const submitButton = await this.page.$('button[type="submit"], .ia-continueButton, .continue-button');
      if (submitButton) {
        await submitButton.click();
        await this.page.waitForTimeout(3000);
        
        // Check for success confirmation
        const successIndicator = await this.page.$('.ia-BasePage-heading, .success-message, [data-testid="success-message"]');
        if (successIndicator) {
          return { success: true, reason: 'Application submitted successfully' };
        }
      }
      
      return { success: false, reason: 'Could not complete application flow' };
    } catch (error) {
      logger.error('Error in Indeed apply flow:', error);
      return { success: false, reason: error.message };
    }
  }

  async fillContactInformation() {
    try {
      // Fill phone number if present
      const phoneInput = await this.page.$('input[name="phoneNumber"], input[id*="phone"]');
      if (phoneInput) {
        await phoneInput.type('(555) 123-4567');
      }
      
      // Continue button
      const continueButton = await this.page.$('button[data-testid="continue-button"], .ia-continueButton');
      if (continueButton) {
        await continueButton.click();
        await this.page.waitForTimeout(2000);
      }
    } catch (error) {
      logger.error('Error filling contact information:', error);
    }
  }

  async handleResumeUpload() {
    try {
      const resumeInput = await this.page.$('input[type="file"][accept*="pdf"], input[name="resume"]');
      if (resumeInput && require('fs').existsSync('./uploads/resume.pdf')) {
        await resumeInput.uploadFile('./uploads/resume.pdf');
        await this.page.waitForTimeout(2000);
      }
      
      const continueButton = await this.page.$('button[data-testid="continue-button"], .ia-continueButton');
      if (continueButton) {
        await continueButton.click();
        await this.page.waitForTimeout(2000);
      }
    } catch (error) {
      logger.error('Error handling resume upload:', error);
    }
  }

  async handleCoverLetter(job) {
    try {
      const coverLetterTextarea = await this.page.$('textarea[name="coverLetter"], textarea[id*="cover"]');
      if (coverLetterTextarea) {
        const coverLetter = `Dear Hiring Manager,

I am writing to express my strong interest in the ${job.title} position at ${job.company}. With my technical skills and passion for software development, I believe I would be a valuable addition to your team.

I am excited about the opportunity to contribute to ${job.company} and would welcome the chance to discuss how my skills and experience align with your needs.

Thank you for your consideration.

Best regards,
[Your Name]`;
        
        await coverLetterTextarea.type(coverLetter);
        await this.page.waitForTimeout(1000);
      }
      
      const continueButton = await this.page.$('button[data-testid="continue-button"], .ia-continueButton');
      if (continueButton) {
        await continueButton.click();
        await this.page.waitForTimeout(2000);
      }
    } catch (error) {
      logger.error('Error handling cover letter:', error);
    }
  }

  async handleAdditionalQuestions() {
    try {
      // Handle common questions
      const questions = await this.page.$$('.ia-Questions-item, .question-item');
      
      for (const question of questions) {
        try {
          const questionText = await question.$eval('.ia-Questions-itemTitle, .question-title', el => el.textContent);
          
          // Handle yes/no questions
          const yesButton = await question.$('button[data-testid="yes-button"], input[value="yes"]');
          const noButton = await question.$('button[data-testid="no-button"], input[value="no"]');
          
          if (questionText.toLowerCase().includes('authorized to work')) {
            if (yesButton) await yesButton.click();
          } else if (questionText.toLowerCase().includes('require sponsorship')) {
            if (noButton) await noButton.click();
          } else if (questionText.toLowerCase().includes('experience')) {
            if (yesButton) await yesButton.click();
          }
          
          // Handle dropdown selections
          const selectElement = await question.$('select');
          if (selectElement) {
            await selectElement.select('2-4 years'); // Default experience
          }
          
          // Handle text inputs
          const textInput = await question.$('input[type="text"], textarea');
          if (textInput) {
            await textInput.type('Yes, I have relevant experience in this area.');
          }
          
        } catch (e) {
          logger.warn('Error handling individual question:', e);
        }
      }
      
      const continueButton = await this.page.$('button[data-testid="continue-button"], .ia-continueButton');
      if (continueButton) {
        await continueButton.click();
        await this.page.waitForTimeout(2000);
      }
    } catch (error) {
      logger.error('Error handling additional questions:', error);
    }
  }

  async getApplicationStats() {
    return {
      totalApplications: this.appliedJobs.size,
      appliedJobs: Array.from(this.appliedJobs)
    };
  }
}

module.exports = IndeedService;
