const dotenv = require('dotenv');
dotenv.config();

module.exports = {
  indeed: {
    email: process.env.INDEED_EMAIL,
    password: process.env.INDEED_PASSWORD,
    baseUrl: 'https://www.indeed.com'
  },
  search: {
    keywords: process.env.SEARCH_KEYWORDS?.split(',') || ['software engineer'],
    location: process.env.LOCATION || 'New York, NY',
    salaryMin: parseInt(process.env.SALARY_MIN) || 50000,
    radius: 25
  },
  automation: {
    applicationDelay: parseInt(process.env.APPLICATION_DELAY) || 5000,
    maxApplicationsPerDay: parseInt(process.env.MAX_APPLICATIONS_PER_DAY) || 10,
    headless: true,
    timeout: 30000
  },
  logging: {
    level: process.env.LOG_LEVEL || 'info'
  },
  server: {
    port: process.env.PORT || 3000
  }
};
