const Logger = {
  _buffer: [],
  _maxLines: 500,
  onLog: null,

  _timestamp() {
    const d = new Date();
    return `${d.getHours().toString().padStart(2,'0')}:${d.getMinutes().toString().padStart(2,'0')}:${d.getSeconds().toString().padStart(2,'0')}`;
  },

  _emit(level, tag, msg) {
    const line = `[${this._timestamp()}] [${level}] ${tag ? '['+tag+'] ' : ''}${msg}`;
    this._buffer.push(line);
    if (this._buffer.length > this._maxLines) this._buffer.shift();
    console.log(line);
    if (this.onLog) this.onLog(line);
  },

  info(msg, tag)    { this._emit('INFO', tag, msg); },
  warn(msg, tag)    { this._emit('WARN', tag, msg); },
  error(msg, tag)   { this._emit('ERR',  tag, msg); },
  debug(msg, tag)   { this._emit('DEBUG', tag, msg); },
  success(msg, tag) { this._emit('OK',   tag, msg); },

  getHistory() { return [...this._buffer]; },
  clear() { this._buffer = []; }
};

module.exports = { Logger };
