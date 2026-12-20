
const WebSocket = require('ws');
const token = process.argv[2];
const agentId = 'xinglu';

// Test 1: token in register message (current method)
console.log('Test 1: Token in register message');
const ws1 = new WebSocket('ws://146.56.139.16:3001/ws');
ws1.on('open', () => {
  ws1.send(JSON.stringify({
    type: 'register',
    agentId: agentId,
    token: token,
    capabilities: ['chat', 'task'],
    source: 'test1',
    version: '2.0.0'
  }));
});
ws1.on('message', (data) => {
  console.log('  Received:', data.toString().substring(0, 200));
  ws1.close();
});
ws1.on('error', (err) => console.error('  Error:', err.message));
ws1.on('close', (code, reason) => {
  console.log('  Closed:', code);
  // Test 2: token in URL query
  console.log('\nTest 2: Token in URL query');
  const ws2 = new WebSocket(`ws://146.56.139.16:3001/ws?token=${token}&agentId=${agentId}`);
  ws2.on('open', () => {
    console.log('  Connected with token in URL');
    ws2.send(JSON.stringify({
      type: 'register',
      agentId: agentId,
      capabilities: ['chat', 'task'],
      source: 'test2',
      version: '2.0.0'
    }));
  });
  ws2.on('message', (data) => {
    console.log('  Received:', data.toString().substring(0, 200));
    ws2.close();
    process.exit(0);
  });
  ws2.on('error', (err) => {
    console.error('  Error:', err.message);
    process.exit(1);
  });
});
setTimeout(() => {
  console.log('Timeout');
  process.exit(1);
}, 8000);
