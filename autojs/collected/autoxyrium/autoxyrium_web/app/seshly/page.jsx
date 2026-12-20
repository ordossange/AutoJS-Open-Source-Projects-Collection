export const metadata = {
  title: 'Seshly',
};

export default function Seshly() {
  return (
    <main className="relative">
      <section className="py-20 sm:py-28">
        <div className="container-shell">
          <div className="max-w-4xl mx-auto">
            <h1 className="text-4xl sm:text-5xl font-bold mb-6">Seshly</h1>

            <h2 className="text-2xl font-semibold mt-8 mb-4">Description</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              Seshly is an education technology platform developed by AutoXyrium (Pty) Ltd. It connects students with tutors for real-time online learning and provides access to academic resources and AI-assisted study tools.
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">Services Offered</h2>
            <ul className="list-disc list-inside text-[#9FB3C8] leading-relaxed mb-6 space-y-1">
              <li>On-demand tutoring sessions between students and tutors</li>
              <li>Digital academic resources, including notes and study materials</li>
              <li>AI-assisted learning tools that guide step-by-step understanding</li>
            </ul>

            <h2 className="text-2xl font-semibold mt-8 mb-4">How Payments Work</h2>
            <ul className="list-disc list-inside text-[#9FB3C8] leading-relaxed mb-6 space-y-1">
              <li>Students pay tutors for live tutoring sessions through the platform</li>
              <li>Users can purchase digital academic resources</li>
              <li>Payments are processed through the platform using Paystack</li>
              <li>AutoXyrium facilitates these transactions and charges a service fee</li>
            </ul>

            <h2 className="text-2xl font-semibold mt-8 mb-4">Policies</h2>
            <p className="text-[#9FB3C8] leading-relaxed mb-4">
              Terms and Conditions: <a href="https://www.autoxyrium.com/terms" className="text-[#12D6B4] hover:underline">https://www.autoxyrium.com/terms</a>
            </p>
            <p className="text-[#9FB3C8] leading-relaxed mb-4">
              Refund Policy: <a href="https://www.autoxyrium.com/refund-policy" className="text-[#12D6B4] hover:underline">https://www.autoxyrium.com/refund-policy</a>
            </p>
            <p className="text-[#9FB3C8] leading-relaxed mb-6">
              Account Deletion: <a href="https://www.autoxyrium.com/account-deletion" className="text-[#12D6B4] hover:underline">https://www.autoxyrium.com/account-deletion</a>
            </p>

            <h2 className="text-2xl font-semibold mt-8 mb-4">Ownership</h2>
            <p className="text-[#9FB3C8] leading-relaxed">
              Seshly is a product of AutoXyrium (Pty) Ltd.
            </p>
          </div>
        </div>
      </section>
    </main>
  );
}