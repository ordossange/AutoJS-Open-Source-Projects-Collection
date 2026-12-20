import winston from "winston";
import DailyRotateFile from "winston-daily-rotate-file";

const fileTransport = new DailyRotateFile({
  filename: "logs/app-%DATE%.log",
  datePattern: "YYYY-MM-DD",
  maxFiles: "30d",
});

const consoleTransport = new winston.transports.Console({
  format: winston.format.printf(({ message }) => message),
});

export const logger = winston.createLogger({
  transports: [fileTransport, consoleTransport],
});
