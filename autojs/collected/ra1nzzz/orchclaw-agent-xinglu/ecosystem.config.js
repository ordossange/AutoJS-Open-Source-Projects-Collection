module.exports = {
  apps: [{
    name: "xinglu",
    script: "/Users/yitao/orchclaw-agent-xinglu/start.py",
    interpreter: "/Users/yitao/orchclaw-agent-xinglu/venv/bin/python3",
    cwd: "/Users/yitao/orchclaw-agent-xinglu",
    env: {
      PYTHONPATH: "/Users/yitao/orchclaw-agent-xinglu",
    },
    autorestart: true,
    max_restarts: 10,
    restart_delay: 5000,
    log_date_format: "YYYY-MM-DD HH:mm:ss",
    error_file: "/Users/yitao/orchclaw-agent-xinglu/logs/error.log",
    out_file: "/Users/yitao/orchclaw-agent-xinglu/logs/out.log",
  }]
}
