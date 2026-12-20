import { redirect } from "next/navigation";
import LoginForm from "@/components/LoginForm";
import { isAuthenticated } from "@/lib/auth";

export const dynamic = "force-dynamic";

export default async function LoginPage() {
  if (await isAuthenticated()) redirect("/");
  return (
    <main className="mx-auto flex min-h-screen max-w-[1240px] flex-col justify-between px-6 py-8 md:px-10">
      <div className="flex items-center justify-between">
        <span className="label">Sudoku Automate · accès privé</span>
        <span className="label hidden sm:inline">ADB × vision × autonomie</span>
      </div>

      <section className="grid items-end gap-12 py-16 md:grid-cols-[1.4fr_1fr]">
        <div>
          <h1 className="mega">
            Il joue.
            <br />
            Vous
            <br />
            <em>regardez.</em>
          </h1>
        </div>
        <div className="flex flex-col gap-8">
          <p className="max-w-sm text-lg leading-snug">
            Une seule clé ouvre la salle de contrôle&nbsp;: l’écran du téléphone émulé, la vitesse, la
            configuration et le bouton <strong>PRÊT</strong>.
          </p>
          <LoginForm />
        </div>
      </section>

      <div className="flex items-end justify-between gap-6">
        <span className="label">Mot de passe défini par DASHBOARD_PASSWORD (.env)</span>
        <div className="disc h-16 w-16 bg-[var(--lime)]" aria-hidden />
      </div>
    </main>
  );
}
