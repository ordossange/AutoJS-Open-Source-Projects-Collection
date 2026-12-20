// Netlify Serverless Function for Email Notification
// Dispatches incoming enquiry notifications using Resend if RESEND_API_KEY is configured

export const handler = async (event: any) => {
  if (event.httpMethod !== "POST") {
    return {
      statusCode: 405,
      body: JSON.stringify({ error: "Method not allowed" }),
    };
  }

  try {
    const data = JSON.parse(event.body || "{}");
    const { name, email, phone, message, itemName, itemReference, country, subject } = data;

    const contactEmail = process.env.CONTACT_EMAIL || "andyinvestments31@gmail.com";
    const resendApiKey = process.env.RESEND_API_KEY;

    if (resendApiKey) {
      const emailContent = `
        <h2>New AutoOxx Vehicle Enquiry</h2>
        <p><strong>Item / Vehicle:</strong> ${itemName || "General"}</p>
        <p><strong>Reference / Lot:</strong> ${itemReference || "N/A"}</p>
        <hr/>
        <p><strong>Customer Name:</strong> ${name}</p>
        <p><strong>Email Address:</strong> <a href="mailto:${email}">${email}</a></p>
        <p><strong>Phone:</strong> ${phone || "Not provided"}</p>
        <p><strong>Destination:</strong> ${country || "Not provided"}</p>
        <p><strong>Message:</strong></p>
        <blockquote style="background:#f4f4f4;padding:12px;border-left:4px solid #D4AF37;">
          ${message}
        </blockquote>
      `;

      const response = await fetch("https://api.resend.com/emails", {
        method: "POST",
        headers: {
          "Authorization": `Bearer ${resendApiKey}`,
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          from: "AutoOxx Inquiries <onboarding@resend.dev>",
          to: [contactEmail],
          reply_to: email,
          subject: subject || `New AutoOxx Enquiry — ${itemName || "General"}`,
          html: emailContent,
        }),
      });

      if (!response.ok) {
        const errorText = await response.text();
        console.warn("Resend API response error:", errorText);
      }
    }

    return {
      statusCode: 200,
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ success: true, message: "Enquiry received" }),
    };
  } catch (error: any) {
    console.error("Function error:", error);
    return {
      statusCode: 500,
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ error: error.message || "Internal server error" }),
    };
  }
};
