import fs from "fs";
import dotenv from "dotenv";
dotenv.config();
const fileConfig = JSON.parse(fs.readFileSync("./config.json", "utf8"));
export const config = { mongodbUri: process.env.MONGODB_URI, ...fileConfig };
