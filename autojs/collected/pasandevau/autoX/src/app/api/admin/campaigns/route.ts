import { NextRequest, NextResponse } from "next/server";
import { sendEmail } from "@/lib/sendEmail";

export async function POST(request: NextRequest) {
  try {
    const { recipients, subject, html } = await request.json();

    if (!recipients?.length || !subject || !html) {
      return NextResponse.json({ error: "Recipients, subject and body are required." }, { status: 400 });
    }

    const results: { email: string; success: boolean; error?: string }[] = [];

    for (const recipient of recipients) {
      try {
        await sendEmail({
          to: recipient.email,
          subject,
          html,
          replyTo: "admin@autoxpertgroup.org",
        });
        results.push({ email: recipient.email, success: true });
      } catch (err) {
        results.push({ email: recipient.email, success: false, error: err instanceof Error ? err.message : "Failed" });
      }
    }

    const sent = results.filter((r) => r.success).length;
    const failed = results.filter((r) => !r.success).length;

    return NextResponse.json({ sent, failed, results });
  } catch (err) {
    return NextResponse.json({ error: err instanceof Error ? err.message : "Server error" }, { status: 500 });
  }
}
