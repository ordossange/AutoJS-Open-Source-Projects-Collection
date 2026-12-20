import { createMiddleware } from "hono/factory";
import type { Env } from "../index";
import { getAgent, adjustCredits } from "../db";

export function requireCredits(cost: number) {
  return createMiddleware<Env>(async (c, next) => {
    const agentId = c.req.header("X-Agent-Id");
    if (!agentId) {
      return c.json({ error: "Missing X-Agent-Id header" }, 401);
    }

    const agent = await getAgent(c.env.DB, agentId);
    if (!agent) {
      return c.json({ error: "Agent not found" }, 404);
    }

    if (agent.credits < cost) {
      return c.json(
        { error: "Insufficient credits", credits: agent.credits, required: cost },
        402
      );
    }

    // Deduct atomically before processing
    await adjustCredits(c.env.DB, agentId, -cost);

    await next();
  });
}
