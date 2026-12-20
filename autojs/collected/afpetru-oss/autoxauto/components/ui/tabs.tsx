
import React from "react";
import { cn } from "./utils";

const TabsContext = React.createContext<{value:string,setValue:(v:string)=>void}|null>(null);

export function Tabs({ defaultValue, children, className }: { defaultValue:string; children:React.ReactNode; className?:string }) {
  const [value, setValue] = React.useState(defaultValue);
  return <div className={cn(className)}><TabsContext.Provider value={{value,setValue}}>{children}</TabsContext.Provider></div>;
}
export function TabsList({ className, children }: { className?:string; children:React.ReactNode }) {
  return <div className={cn("inline-grid gap-1 p-1 bg-slate-100 rounded-xl", className)}>{children}</div>;
}
export function TabsTrigger({ value, children }: { value:string; children:React.ReactNode }) {
  const ctx = React.useContext(TabsContext)!;
  const active = ctx.value === value;
  return <button onClick={()=>ctx.setValue(value)} className={cn("px-3 py-2 text-sm rounded-lg", active ? "bg-white shadow" : "opacity-70 hover:opacity-100")}>{children}</button>;
}
export function TabsContent({ value, children, className }: { value:string; children:React.ReactNode; className?:string }) {
  const ctx = React.useContext(TabsContext)!;
  if (ctx.value !== value) return null;
  return <div className={cn(className)}>{children}</div>;
}
