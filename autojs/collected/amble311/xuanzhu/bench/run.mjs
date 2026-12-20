// 用 esbuild 打包 bench/run.ts 到临时文件并执行（基准测试的简单入口）。
import { build } from "esbuild";
import { pathToFileURL } from "node:url";

const outfile = "/tmp/xzh-bench-run.cjs";
await build({
  entryPoints: ["bench/run.ts"],
  bundle: true,
  platform: "node",
  format: "cjs",
  outfile,
  logLevel: "error",
});

await import(pathToFileURL(outfile).href);
