/*
 * Auto.js / AutoX.js example agent.
 *
 * First version only demonstrates Gateway integration:
 * - heartbeat
 * - claim one payout task
 * - report progress/result
 * - upload screenshot placeholder
 *
 * It does not automate any real banking or GPO app yet.
 */

const API_BASE = 'http://YOUR_SERVER_IP:3900/api';
const DEVICE_CODE = device.serial || `AUTOJS-${device.getAndroidId()}`;

function postJson(path, body) {
  const res = http.postJson(`${API_BASE}${path}`, body);
  const text = res.body.string();
  const data = JSON.parse(text);
  if (!data.ok) throw new Error(data.message || 'API error');
  return data.data;
}

function heartbeat(status) {
  return postJson('/devices/heartbeat', {
    device_code: DEVICE_CODE,
    device_name: `${device.brand} ${device.model}`,
    agent_version: '0.1.0',
    battery_level: device.getBattery(),
    status,
    metadata: {
      sdk: device.sdkInt,
      width: device.width,
      height: device.height
    }
  });
}

function claimTask() {
  return postJson('/tasks/claim', { device_code: DEVICE_CODE }).task;
}

function reportTask(taskId, status, message, payload) {
  return postJson(`/tasks/${taskId}/progress`, {
    device_code: DEVICE_CODE,
    status,
    message,
    payload
  });
}

function mainLoop() {
  while (true) {
    try {
      heartbeat('idle');
      const task = claimTask();
      if (!task) {
        sleep(5000);
        continue;
      }

      reportTask(task.id, 'running', 'Task received by Auto.js agent', {
        task_no: task.task_no,
        amount: task.amount
      });

      // TODO: Open payout app, fill payout fields, submit, and upload screenshots.
      sleep(3000);

      reportTask(task.id, 'manual', 'Real app automation is not implemented in v0.1.0', {
        reason: 'placeholder_agent'
      });
    } catch (e) {
      log(`Gateway agent error: ${e.message}`);
      try { heartbeat('error'); } catch (_) {}
      sleep(10000);
    }
  }
}

mainLoop();
