import { startup } from "./src/bootstrap/startup.js";
import { runCli } from "./src/cli/cli.js";

const isCliCommand = process.argv.length > 2;

if (isCliCommand) {
  await startup(false);
  await runCli();
} else {
  await startup(true);
}
