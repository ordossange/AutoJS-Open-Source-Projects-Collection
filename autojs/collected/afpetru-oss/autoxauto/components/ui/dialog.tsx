
import React from "react";
import { cn } from "./utils";

const Ctx = React.createContext<{open:boolean,setOpen:(v:boolean)=>void}|null>(null);

export function Dialog({ children, open:openProp, onOpenChange }: { children:React.ReactNode; open?:boolean; onOpenChange?:(v:boolean)=>void }) {
  const [internal, setInternal] = React.useState(false);
  const open = openProp ?? internal;
  const setOpen = (v:boolean)=>{
    if (onOpenChange) onOpenChange(v); else setInternal(v);
  };
  return <Ctx.Provider value={{open,setOpen}}>{children}</Ctx.Provider>;
}

export function DialogTrigger({ asChild, children }: { asChild?:boolean; children:any }) {
  const ctx = React.useContext(Ctx)!;
  const child = React.Children.only(children);
  const onClick = (e:any)=>{
    if (child.props.onClick) child.props.onClick(e);
    ctx.setOpen(true);
  };
  return React.cloneElement(child, { onClick });
}

export function DialogContent({ className, children }: { className?:string; children:React.ReactNode }) {
  const ctx = React.useContext(Ctx)!;
  if (!ctx.open) return null;
  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center">
      <div className="absolute inset-0 bg-black/40" onClick={()=>ctx.setOpen(false)}></div>
      <div className={cn("relative bg-white rounded-2xl shadow-2xl w-[92vw] max-w-2xl p-4", className)}>
        {children}
      </div>
    </div>
  );
}

export function DialogHeader({ children }: { children:React.ReactNode }) {
  return <div className="mb-2">{children}</div>;
}
export function DialogTitle({ children }: { children:React.ReactNode }) {
  return <h3 className="text-lg font-semibold">{children}</h3>;
}
