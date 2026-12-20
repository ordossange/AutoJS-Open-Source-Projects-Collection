
import React from "react";
import { cn } from "./utils";

export function Badge({ className, ...props }: React.HTMLAttributes<HTMLSpanElement>) {
  return <span className={cn("inline-flex items-center rounded-md bg-slate-900 text-white text-xs px-2 py-1", className)} {...props} />;
}
