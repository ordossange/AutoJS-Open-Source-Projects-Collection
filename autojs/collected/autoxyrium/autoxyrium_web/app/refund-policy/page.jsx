export const metadata = {
  title: 'Refund Policy',
};

export default function RefundPolicy() {
  return (
    <main className="relative">
      <section className="py-20 sm:py-28">
        <div className="container-shell">
          <div className="max-w-4xl mx-auto">
            <h1 className="text-4xl sm:text-5xl font-bold mb-6">AutoXyrium and Seshly Refund Policy</h1>
            <p className="text-[#8EA4BB] mb-8">Effective Date: April 2026</p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">1. General Rule</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              Unless required by law or explicitly stated otherwise, payments made for digital services, tutoring time, subscriptions, unlocks, credits, or platform features are generally non-refundable once delivered, activated, consumed, booked, or used.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">2. Eligible Refund Situations</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-4">
              A refund may be considered where:
            </p>
            <ul className="list-disc list-inside text-[#9FB3C8] leading-relaxed mb-6 space-y-1">
              <li>A user was charged multiple times in error</li>
              <li>A payment was processed but the purchased service was not delivered due to a verified platform-side failure</li>
              <li>Unauthorized transactions are confirmed after investigation</li>
              <li>A tutor session was paid for but could not reasonably occur due to a verified technical failure caused by the platform</li>
              <li>Refund is otherwise required by applicable law</li>
            </ul>

            <h2 className="text-2xl font-semibold mt-8 mb-4">3. Non-Refundable Situations</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-4">
              Refunds are generally not available for:
            </p>
            <ul className="list-disc list-inside text-[#9FB3C8] leading-relaxed mb-6 space-y-1">
              <li>Change of mind</li>
              <li>Missed sessions caused by the user</li>
              <li>Dissatisfaction based only on personal preference where the service was delivered</li>
              <li>Partially or fully consumed tutoring time</li>
              <li>Used credits, unlocks, digital tools, or subscriptions</li>
              <li>Delays or issues caused by third-party internet, device, or user-side problems</li>
            </ul>

            <h2 className="text-2xl font-semibold mt-8 mb-4">4. Tutor-Related Transactions</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              Where tutoring is delivered through the platform, refund decisions may depend on session records, timing data, platform logs, dispute reviews, and whether the session was substantially delivered.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">5. Review Process</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              Refund requests may be reviewed case by case. We may request transaction details, session details, account details, or supporting information before making a decision.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">6. Chargebacks and Abuse</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              Users must not abuse chargebacks or refund mechanisms. Fraudulent disputes, abuse, or repeated refund misuse may result in account restrictions, permanent suspension, or legal escalation where appropriate.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">7. Processing Time</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              If a refund is approved, processing times depend on the payment provider, bank, or card issuer and may vary.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">8. Contact</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              To request a refund review, contact:
            </p>
            <p className="text-[#9FB3C8] leading-relaxed mb-4">
              Email: refund@autoxyrium.com
            </p>

            <p className="text-[#8EA4BB] mt-12 text-sm">Last updated: April 2026</p>
          </div>
        </div>
      </section>
    </main>
  );
}