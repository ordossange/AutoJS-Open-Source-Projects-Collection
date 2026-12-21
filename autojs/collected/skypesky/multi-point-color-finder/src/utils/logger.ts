/**
 * 日志工具 - 控制前端日志开关
 * 开发模式下默认开启，生产模式默认关闭
 */

/* eslint-disable no-console */
const isDevelopment = import.meta.env.DEV;

/**
 * 日志开关：
 * - true: 打印日志
 * - false: 不打印日志
 *
 * 开发环境默认 true，生产环境默认 false
 */
const LOG_ENABLED = isDevelopment;

type LogMethod = (...args: unknown[]) => void;

const noop: LogMethod = () => {};

const logger: {
  log: LogMethod;
  info: LogMethod;
  warn: LogMethod;
  error: LogMethod;
  debug: LogMethod;
} = {
  log: LOG_ENABLED ? console.log.bind(console) : noop,
  info: LOG_ENABLED ? console.info.bind(console) : noop,
  warn: LOG_ENABLED ? console.warn.bind(console) : noop,
  error: LOG_ENABLED ? console.error.bind(console) : noop,
  debug: LOG_ENABLED ? console.debug.bind(console) : noop,
};

export default logger;
