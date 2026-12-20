
import React from "react";
import { cn } from "./utils";

export interface ButtonProps extends React.ButtonHTMLAttributes<HTMLButtonElement> {
  variant?: "default" | "outline" | "secondary";
}

export const Button = React.forwardRef<HTMLButtonElement, ButtonProps>(
  ({ className, variant="default", ...props }, ref) => {
    const styles = {
      default: "bg-slate-900 text-white hover:bg-slate-800",
      outline: "border border-slate-300 hover:bg-slate-50",
      secondary: "bg-slate-100 hover:bg-slate-200",
    }[variant];
    return <button ref={ref} className={cn("px-3 py-2 rounded-xl text-sm transition", styles, className)} {...props} />;
  }
);
Button.displayName = "Button";
