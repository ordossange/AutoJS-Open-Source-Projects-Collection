
const WebSocket = require('ws');
const agentId = process.argv[2];
const token = process.argv[3];

const ws = new WebSocket('ws://146.56.139.16:3001/ws');
ws.on('open', () => {
  ws.send(JSON.stringify({
    type: 'register',
    agentId: agentId,
    token: token,
    capabilities: ['chat', 'task'],
    source: 'test',
    version: '2.0.0'
  }));
});
ws.on('message', (data) => {
  console.log(data.toString().substring(0, 200));
  ws.close();
  process.exit(0);
});
ws.on('error', (err) => {
  console.error(err.message);
  process.exit(1);
});
setTimeout(() => { console.log('timeout'); process.exit(1); }, 5000);
