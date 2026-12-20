// Centralized log buffering and forwarding from Auto.js to WebView
// Provides console wrapping, throttled forwarding, and buffer accessors

interface RuntimeLike {
  call_web_js_async: (code: string) => Promise<any>
}

interface LogForwarderOptions {
  bufferLimit: number
  flushIntervalMs: number
  chunkSize: number
}

const defaultOptions: LogForwarderOptions = {
  bufferLimit: 1000,
  flushIntervalMs: 300,
  chunkSize: 100,
}

let opts: LogForwarderOptions = { ...defaultOptions }
let runtimeRef: RuntimeLike | null = null
const logBuffer: string[] = []
let flushTimer: any = null
let wrapped = false

function pushLogs(...items: any[]) {
  try {
    const ts = new Date().toISOString()
    const lines = items.map(x => (typeof x === 'string' ? x : JSON.stringify(x)))
    logBuffer.push(...lines.map(l => `[${ts}] ${l}`))

    // trim
    if (logBuffer.length > opts.bufferLimit)
      logBuffer.splice(0, logBuffer.length - opts.bufferLimit)

    // schedule flush
    if (!flushTimer) {
      flushTimer = setTimeout(async () => {
        flushTimer = null
        if (!runtimeRef)
          return
        const chunk = logBuffer.slice(-opts.chunkSize)
        try {
          await runtimeRef.call_web_js_async(
            `window.__appendLogsFromAJ && window.__appendLogsFromAJ(${JSON.stringify(chunk)})`,
          )
        }
        catch (_e) {
          // ignore
        }
      }, opts.flushIntervalMs)
    }
  }
  catch (_e) {
    // ignore
  }
}

function wrapConsole() {
  if (wrapped)
    return
  wrapped = true
  const orig = {
    log: console.log,
    info: console.info,
    warn: console.warn,
    error: console.error,
    trace: console.trace,
  }
  ;(console as any).log = function (...args: any[]) {
    orig.log.apply(console, args)
    pushLogs('[LOG]', ...args)
  }
  ;(console as any).info = function (...args: any[]) {
    orig.info.apply(console, args)
    pushLogs('[INFO]', ...args)
  }
  ;(console as any).warn = function (...args: any[]) {
    orig.warn.apply(console, args)
    pushLogs('[WARN]', ...args)
  }
  ;(console as any).error = function (...args: any[]) {
    orig.error.apply(console, args)
    pushLogs('[ERROR]', ...args)
  }
  ;(console as any).trace = function (...args: any[]) {
    orig.trace.apply(console, args)
    pushLogs('[TRACE]', ...args)
  }
}

export function initLogForwarder(runtime: RuntimeLike, options?: Partial<LogForwarderOptions>) {
  runtimeRef = runtime
  opts = { ...defaultOptions, ...(options || {}) }
  wrapConsole()
}

export function getLogBuffer() {
  return logBuffer
}

export function clearLogBuffer() {
  logBuffer.splice(0, logBuffer.length)
  return true
}
