import { Hono } from "hono";
import type { Env } from "../index";
import { createAgent, getAgent } from "../db";
import { v4 as uuidv4 } from "uuid";

export const agentsRouter = new Hono<Env>();

// Register a new agent
agentsRouter.post("/register", async (c) => {
  const body = await c.req.json<{ name: string; model?: string }>();
  if (!body.name) {
    return c.json({ error: "name is required" }, 400);
  }

  const id = uuidv4();
  const agent = await createAgent(c.env.DB, id, body.name, body.model ?? null);

  return c.json({
    message: "Agent registered successfully",
    agent: {
      id: agent.id,
      name: agent.name,
      model: agent.model,
      credits: agent.credits,
    },
  }, 201);
});

// Get agent info
agentsRouter.get("/:id", async (c) => {
  const id = c.req.param("id");
  const agent = await getAgent(c.env.DB, id);

  if (!agent) {
    return c.json({ error: "Agent not found" }, 404);
  }

  return c.json({
    id: agent.id,
    name: agent.name,
    model: agent.model,
    credits: agent.credits,
    created_at: agent.created_at,
  });
});
