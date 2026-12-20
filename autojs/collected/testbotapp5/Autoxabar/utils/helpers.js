const moment = require('moment');

const sleep = (ms) => new Promise((resolve) => setTimeout(resolve, ms));

const randomDelay = (min = 1000, max = 5000) => {
  const delay = Math.floor(Math.random() * (max - min) + min);
  return sleep(delay);
};

const formatDuration = (seconds) => {
  if (seconds < 60) return `${seconds} soniya`;
  if (seconds < 3600) return `${Math.floor(seconds / 60)} daqiqa`;
  return `${Math.floor(seconds / 3600)} soat ${Math.floor((seconds % 3600) / 60)} daqiqa`;
};

const formatDate = (iso) => {
  if (!iso) return 'Yo\'q';
  return moment(iso).format('DD.MM.YYYY HH:mm');
};

const formatRelative = (iso) => {
  if (!iso) return 'Yo\'q';
  return moment(iso).fromNow();
};

const escape = (text) => {
  if (!text) return '';
  return text
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;');
};

const chunkArray = (arr, size) => {
  const result = [];
  for (let i = 0; i < arr.length; i += size) {
    result.push(arr.slice(i, i + size));
  }
  return result;
};

const truncate = (text, max = 50) => {
  if (!text) return '';
  return text.length > max ? text.substring(0, max) + '...' : text;
};

const getRunningTime = (startedAt) => {
  if (!startedAt) return '0 soniya';
  const diff = Math.floor((Date.now() - new Date(startedAt).getTime()) / 1000);
  return formatDuration(diff);
};

const parsePhoneNumber = (phone) => {
  return phone.replace(/[^+\d]/g, '');
};

module.exports = {
  sleep,
  randomDelay,
  formatDuration,
  formatDate,
  formatRelative,
  escape,
  chunkArray,
  truncate,
  getRunningTime,
  parsePhoneNumber,
};
