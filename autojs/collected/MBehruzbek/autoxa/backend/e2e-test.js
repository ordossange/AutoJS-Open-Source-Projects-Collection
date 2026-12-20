const axios = require('axios');

async function runE2ETest() {
  const BACKEND_URL = 'http://localhost:3001';
  console.log('--- Starting E2E Test ---');

  try {
    // 1. Get services
    console.log('1. Fetching services...');
    const services = await axios.get(`${BACKEND_URL}/api/services`);
    if (!services.data || services.data.length === 0) {
      console.log('No services found. Ensure database is seeded.');
    }
    
    // 2. Get service types
    console.log('2. Fetching service types...');
    const types = await axios.get(`${BACKEND_URL}/api/service-types`);
    if (!types.data || types.data.length === 0) {
      console.log('No service types found. Ensure database is seeded.');
    }

    console.log('E2E Basic Test Completed Successfully!');
  } catch (err) {
    console.error('E2E Test Failed:', err.message);
  }
}

runE2ETest();
