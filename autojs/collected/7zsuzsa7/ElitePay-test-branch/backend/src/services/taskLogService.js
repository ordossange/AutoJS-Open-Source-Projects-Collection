async function writeTaskLog(conn, taskId, action, message, payload = null, actorType = 'system', actorId = null) {
  await conn.execute(
    `INSERT INTO gateway_task_logs
     (task_id, action, message, payload_json, actor_type, actor_id, created_at)
     VALUES (?, ?, ?, ?, ?, ?, NOW())`,
    [
      taskId,
      action,
      message || null,
      payload ? JSON.stringify(payload) : null,
      actorType,
      actorId
    ]
  );
}

module.exports = { writeTaskLog };
