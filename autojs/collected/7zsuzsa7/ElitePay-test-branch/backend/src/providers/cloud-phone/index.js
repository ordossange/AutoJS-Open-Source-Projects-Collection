const bitcloudProvider = require('./bitcloud.provider');
const geelarkProvider = require('./geelark.provider');

const providers = {
  bitcloud: bitcloudProvider,
  geelark: geelarkProvider
};

function getProviderName() {
  return String(process.env.CLOUD_PHONE_PROVIDER || 'geelark').trim().toLowerCase();
}

function getProvider() {
  const name = getProviderName();
  const provider = providers[name];
  if (!provider) {
    const err = new Error(`Unsupported cloud phone provider: ${name}`);
    err.status = 500;
    throw err;
  }
  return provider;
}

function getProviderInfo() {
  const provider = getProvider();
  return {
    provider: provider.name,
    available_providers: Object.keys(providers)
  };
}

module.exports = {
  getProvider,
  getProviderInfo
};
