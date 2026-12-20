import Navbar from '@/components/Navbar';
import Footer from '@/components/Footer';
import styles from './finance.module.css';

export default function FinancePage() {
  return (
    <main>
      <Navbar />
      <div className={styles.hero}>
        <div className="container">
          <h1>Drive Now, Pay <span className={styles.highlight}>Later</span></h1>
          <p>Zero Down Payment & Easy Bank Finance Solutions for Everyone in the UAE.</p>
        </div>
      </div>

      <section className={styles.infoSection}>
        <div className="container">
          <div className={styles.grid}>
            <div className={styles.card}>
              <div className={styles.icon}>💰</div>
              <h2>Zero Down Payment</h2>
              <p>Own your dream car without paying a single Dirham upfront. Applicable for all our quality-preloved cars.</p>
            </div>
            <div className={styles.card}>
              <div className={styles.icon}>🏦</div>
              <h2>Bank Finance</h2>
              <p>We work with all major UAE banks to get you the lowest interest rates and quick approvals.</p>
            </div>
            <div className={styles.card}>
              <div className={styles.icon}>📄</div>
              <h2>Minimal Documentation</h2>
              <p>Just provide your basic documents, and we'll handle the entire bank process for you.</p>
            </div>
          </div>

          <div className={styles.docsSection}>
            <h2>Documents Required for Financing</h2>
            <div className={styles.docsGrid}>
              <div className={styles.docItem}>
                <span className={styles.docIcon}>🆔</span>
                <h4>Emirates ID</h4>
                <p>Valid original and copy.</p>
              </div>
              <div className={styles.docItem}>
                <span className={styles.docIcon}>🪪</span>
                <h4>Driving License</h4>
                <p>Valid UAE Driving License.</p>
              </div>
              <div className={styles.docItem}>
                <span className={styles.docIcon}>📑</span>
                <h4>Visa & Passport</h4>
                <p>Valid residency visa and passport copy.</p>
              </div>
              <div className={styles.docItem}>
                <span className={styles.docIcon}>📊</span>
                <h4>Bank Statements</h4>
                <p>Previous 6 months personal bank statements.</p>
              </div>
              <div className={styles.docItem}>
                <span className={styles.docIcon}>🖋️</span>
                <h4>Salary Certificate</h4>
                <p>Current employer salary certificate.</p>
              </div>
            </div>
          </div>

          <div className={styles.calculatorSection}>
            <h2>EMI Calculator</h2>
            <div className={styles.calcCard}>
              <div className={styles.inputGroup}>
                <label>Car Price (AED)</label>
                <input type="number" defaultValue="100000" />
              </div>
              <div className={styles.inputGroup}>
                <label>Interest Rate (%)</label>
                <input type="number" defaultValue="3.5" />
              </div>
              <div className={styles.inputGroup}>
                <label>Tenure (Years)</label>
                <select defaultValue="5">
                  <option value="1">1 Year</option>
                  <option value="2">2 Years</option>
                  <option value="3">3 Years</option>
                  <option value="4">4 Years</option>
                  <option value="5">5 Years</option>
                </select>
              </div>
              <div className={styles.result}>
                <span>Estimated Monthly EMI</span>
                <h3>AED 1,850</h3>
              </div>
            </div>
          </div>
        </div>
      </section>
      <Footer />
    </main>
  );
}
