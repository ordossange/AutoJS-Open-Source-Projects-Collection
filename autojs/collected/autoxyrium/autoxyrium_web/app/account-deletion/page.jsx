export const metadata = {
  title: 'Account Deletion Request',
};

export default function AccountDeletion() {
  return (
    <main className="relative">
      <section className="py-20 sm:py-28">
        <div className="container-shell">
          <div className="max-w-4xl mx-auto">
            <h1 className="text-4xl sm:text-5xl font-bold mb-6">Account Deletion Request</h1>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              Seshly users who want to delete their account may request account deletion by emailing support@autoxyrium.com.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">Required Information</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-4">
              To process an account deletion request, please email us with all of the following information:
            </p>
            <ul className="list-disc list-inside text-[#9FB3C8] leading-relaxed mb-6 space-y-1">
              <li>The email address linked to your Seshly account</li>
              <li>Proof that you own the account</li>
              <li>A certified identification document</li>
              <li>The reason for requesting account deletion</li>
            </ul>

            <h2 className="text-2xl font-semibold mt-8 mb-4">Processing Note</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              We may request additional information where reasonably necessary to verify identity and prevent unauthorized deletion requests.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">Data Handling and Privacy</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-4">
              Once the account deletion request has been verified and completed, we will send you a confirmation that your account has been deleted.
            </p>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              After that confirmation has been sent, the proof of identification and the email used for the deletion verification process will be deleted from our records, except where retention is required by law or for legitimate security, fraud-prevention, or compliance purposes.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">Retention Notice</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              Some limited records may be retained where required by law, needed for security, fraud prevention, financial compliance, dispute resolution, or enforcement of our legal rights and obligations.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">Important Note</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              Deletion of an account may result in loss of access to tutoring history, notes, messages, and other associated Seshly data, subject to legal retention requirements.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">Contact</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-4">Email: support@autoxyrium.com</p>

            <p className="text-[#8EA4BB] mt-12 text-sm">
              This page is provided to support account deletion requests for Seshly users and to meet app compliance requirements.
            </p>
          </div>
        </div>
      </section>
    </main>
  );
}
