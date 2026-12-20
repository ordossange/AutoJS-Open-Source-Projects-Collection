import { NextRequest, NextResponse } from "next/server";
import { sendEmail } from "@/lib/sendEmail";
import {
  crmSignupThankYouEmail,
  crmSignupAlertEmail,
} from "@/lib/emailTemplates";
import { supabase } from "@/lib/supabase";

export async function POST(request: NextRequest) {
  try {
    const body = await request.json();
    const {
      name,
      phone,
      email,
      vehicleMake,
      vehicleModel,
      vehicleYear,
      rego,
      serviceInterval,
      notes,
    } = body;

    // ── Validation ────────────────────────────────────────────────
    if (!name || !phone) {
      return NextResponse.json(
        { error: "Name and phone are required." },
        { status: 400 }
      );
    }
    if (!vehicleMake || !vehicleModel) {
      return NextResponse.json(
        { error: "Please tell us what vehicle you drive." },
        { status: 400 }
      );
    }

    const admin = process.env.GOOGLE_CALENDAR_ID ?? "admin@autoxpertgroup.org";
    const safeEmail: string | undefined = email?.trim() || undefined;

    const sharedData = {
      customerName:    name,
      vehicleMake:     vehicleMake,
      vehicleModel:    vehicleModel,
      vehicleYear:     vehicleYear || undefined,
      rego:            rego || undefined,
    };

    // ── 1) Send internal alert to staff (always) ──────────────────
    await sendEmail({
      to: admin,
      subject: `🎉 New CRM Signup — ${name} — ${vehicleMake} ${vehicleModel}`,
      html: crmSignupAlertEmail({
        ...sharedData,
        email:           safeEmail ?? "",
        phone:           phone,
        serviceInterval: serviceInterval || undefined,
        notes:           notes || undefined,
      }),
    });

    // ── 2) Send thank-you email to customer (if email provided) ───
    if (safeEmail) {
      await sendEmail({
        to: safeEmail,
        replyTo: admin,
        subject: `🎉 You're in! Welcome to AutoXpert Group`,
        html: crmSignupThankYouEmail(sharedData),
      });
    }

    // ── 3) Persist to Supabase (non-blocking) ─────────────────────
    supabase
      .from("leads")
      .insert({
        type:    "crm_signup",
        name,
        phone,
        email:   safeEmail ?? "",
        service: serviceInterval ?? "",
        suburb:  rego ?? "",                       // re-purpose "rego" into the suburb field so we don't lose vehicle info
        message: [
          vehicleYear ? `Year: ${vehicleYear}` : "",
          vehicleMake  ? `Make: ${vehicleMake}`  : "",
          vehicleModel ? `Model: ${vehicleModel}`: "",
          rego         ? `Rego: ${rego}`         : "",
          notes        ? `Notes: ${notes}`       : "",
        ].filter(Boolean).join(" | "),
        status:  "new",
      })
      .then(({ error }) => {
        if (error) console.error("[/api/crm-signup] Supabase insert failed:", error.message);
      });

    return NextResponse.json({ success: true, emailed: Boolean(safeEmail) });
  } catch (err) {
    console.error("[/api/crm-signup]", err);
    const message = err instanceof Error ? err.message : "Server error";
    return NextResponse.json({ error: message }, { status: 500 });
  }
}
