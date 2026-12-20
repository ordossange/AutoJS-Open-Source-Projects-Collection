import Link from "next/link";
import { AppShell } from "@/components/app-shell";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";

const items = [
  {
    href: "/generate",
    title: "Generate",
    desc: "Create a new 4-slide post from an unused question.",
  },
  {
    href: "/content",
    title: "Content",
    desc: "Paste text. AI extracts and saves interview questions.",
  },
  {
    href: "/mind",
    title: "Mind",
    desc: "Manage style instructions the AI follows.",
  },
  {
    href: "/history",
    title: "History",
    desc: "View, copy, download, or delete past posts.",
  },
];

export default function Home() {
  return (
    <AppShell>
      <div className="grid gap-4 sm:grid-cols-2">
        {items.map((item) => (
          <Link key={item.href} href={item.href}>
            <Card className="h-full transition-colors hover:bg-muted/50">
              <CardHeader>
                <CardTitle>{item.title}</CardTitle>
              </CardHeader>
              <CardContent>
                <p className="text-sm text-muted-foreground">{item.desc}</p>
              </CardContent>
            </Card>
          </Link>
        ))}
      </div>
    </AppShell>
  );
}