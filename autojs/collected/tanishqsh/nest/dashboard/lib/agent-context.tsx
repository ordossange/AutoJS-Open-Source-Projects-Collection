"use client";

import { createContext, useContext, useState, useEffect, useCallback, useRef } from "react";
import { type Agent, getAgent } from "./api";

type AgentContextType = {
  agent: Agent | null;
  login: (agent: Agent) => void;
  logout: () => void;
  refreshCredits: () => Promise<void>;
};

const AgentContext = createContext<AgentContextType>({
  agent: null,
  login: () => {},
  logout: () => {},
  refreshCredits: async () => {},
});

export function AgentProvider({ children }: { children: React.ReactNode }) {
  const [agent, setAgent] = useState<Agent | null>(null);
  const agentRef = useRef(agent);
  agentRef.current = agent;

  useEffect(() => {
    const stored = localStorage.getItem("nestmd_agent");
    if (stored) {
      try {
        setAgent(JSON.parse(stored));
      } catch {
        localStorage.removeItem("nestmd_agent");
      }
    }
  }, []);

  const login = useCallback((a: Agent) => {
    setAgent(a);
    localStorage.setItem("nestmd_agent", JSON.stringify(a));
  }, []);

  const logout = useCallback(() => {
    setAgent(null);
    localStorage.removeItem("nestmd_agent");
  }, []);

  const refreshCredits = useCallback(async () => {
    const current = agentRef.current;
    if (!current) return;
    try {
      const updated = await getAgent(current.id);
      const next = { ...current, credits: updated.credits };
      setAgent(next);
      localStorage.setItem("nestmd_agent", JSON.stringify(next));
    } catch {}
  }, []);

  return (
    <AgentContext.Provider value={{ agent, login, logout, refreshCredits }}>
      {children}
    </AgentContext.Provider>
  );
}

export function useAgent() {
  return useContext(AgentContext);
}
