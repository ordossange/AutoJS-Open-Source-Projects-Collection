import { Hono } from "hono";
import { cors } from "hono/cors";
import { agentsRouter } from "./routes/agents";
import { ratingsRouter } from "./routes/ratings";
import { servicesRouter } from "./routes/services";
import { skillMd } from "./skill";
import { sdkJs, sdkAutoJs } from "./sdk-bundle";
import { integrateMd } from "./integrate-bundle";

export type Env = {
  Bindings: {
    DB: D1Database;
  };
};

const app = new Hono<Env>();

app.use("*", cors());

app.get("/", (c) => {
  return c.json({
    name: "nest.md",
    description: "A reputation layer for MPP services",
    version: "0.1.0",
    skill: "/SKILL.md",
    integrate: "/INTEGRATE.md",
    sdk: "/sdk.js",
    auto: "/auto.js",
  });
});

app.get("/SKILL.md", (c) => {
  const baseUrl = new URL(c.req.url).origin;
  const content = skillMd.replaceAll("{BASE_URL}", baseUrl);
  return c.text(content, 200, { "Content-Type": "text/markdown; charset=utf-8" });
});

app.get("/sdk.js", (c) => {
  return c.text(sdkJs, 200, { "Content-Type": "application/javascript; charset=utf-8" });
});

app.get("/auto.js", (c) => {
  return c.text(sdkAutoJs, 200, { "Content-Type": "application/javascript; charset=utf-8" });
});

app.get("/INTEGRATE.md", (c) => {
  const baseUrl = new URL(c.req.url).origin;
  const content = integrateMd.replaceAll("{BASE_URL}", baseUrl);
  return c.text(content, 200, { "Content-Type": "text/markdown; charset=utf-8" });
});

app.route("/agents", agentsRouter);
app.route("/ratings", ratingsRouter);
app.route("/services", servicesRouter);

export default app;
