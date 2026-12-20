import Navbar from '@/components/Navbar';
import Footer from '@/components/Footer';
import styles from './sell.module.css';

export default function SellPage() {
  return (
    <main style={{ background: '#F8F9FA' }}>
      <Navbar />
      
      <div className={styles.hero}>
        <div className="container">
          <div className={styles.heroContent}>
            <span className={styles.kicker}>Instant Cash Offer</span>
            <h1>Sell Your Car in <span className={styles.highlight}>30 Minutes</span></h1>
            <p>Get a competitive market price and instant payment. We handle all RTA paperwork while you relax.</p>
          </div>
        </div>
      </div>

      <section className={styles.mainSection}>
        <div className="container">
          <div className={styles.layoutGrid}>
            {/* Valuation Form */}
            <div className={styles.formCard}>
              <div className={styles.formHeader}>
                <h2>Get Instant Valuation</h2>
                <p>Provide basic details to receive an estimated price range.</p>
              </div>
              
              <form className={styles.form}>
                <div className={styles.formRow}>
                  <div className={styles.field}>
                    <label>Brand</label>
                    <select className={styles.input}>
                      <option>Select Brand</option>
                      <option>Toyota</option>
                      <option>Nissan</option>
                      <option>Mercedes</option>
                      <option>Lexus</option>
                    </select>
                  </div>
                  <div className={styles.field}>
                    <label>Model</label>
                    <input type="text" placeholder="e.g. Patrol" className={styles.input} />
                  </div>
                </div>

                <div className={styles.formRow}>
                  <div className={styles.field}>
                    <label>Year</label>
                    <select className={styles.input}>
                      <option>Select Year</option>
                      {[2024, 2023, 2022, 2021, 2020, 2019].map(y => (
                        <option key={y}>{y}</option>
                      ))}
                    </select>
                  </div>
                  <div className={styles.field}>
                    <label>Mileage (km)</label>
                    <input type="number" placeholder="e.g. 45000" className={styles.input} />
                  </div>
                </div>

                <div className={styles.divider}></div>

                <div className={styles.field}>
                  <label>Full Name</label>
                  <input type="text" placeholder="Enter your name" className={styles.input} />
                </div>
                
                <div className={styles.field}>
                  <label>Mobile Number</label>
                  <div className={styles.phoneInput}>
                    <span className={styles.prefix}>+971</span>
                    <input type="tel" placeholder="50 XXX XXXX" className={styles.input} />
                  </div>
                </div>

                <button type="submit" className={styles.submitBtn}>
                  Calculate My Car's Value
                </button>
              </form>
            </div>

            {/* Why Sell With Us */}
            <div className={styles.contentSide}>
              <div className={styles.processBox}>
                <h3>Our Simple <span className={styles.highlight}>Process</span></h3>
                <div className={styles.steps}>
                  <div className={styles.step}>
                    <div className={styles.stepNum}>1</div>
                    <div>
                      <h4>Online Valuation</h4>
                      <p>Fill the form and get an instant estimate based on market trends.</p>
                    </div>
                  </div>
                  <div className={styles.step}>
                    <div className={styles.stepNum}>2</div>
                    <div>
                      <h4>Home Inspection</h4>
                      <p>Our expert visits your location for a free 30-min inspection.</p>
                    </div>
                  </div>
                  <div className={styles.step}>
                    <div className={styles.stepNum}>3</div>
                    <div>
                      <h4>Instant Payment</h4>
                      <p>Accept our offer and get paid immediately via bank transfer.</p>
                    </div>
                  </div>
                </div>
              </div>

              <div className={styles.trustBox}>
                <h3>Why <span className={styles.highlight}>AutoX</span>?</h3>
                <ul className={styles.trustList}>
                  <li>✨ Best Market Price Guarantee</li>
                  <li>📄 100% RTA Documentation Support</li>
                  <li>🏠 Free Doorstep Inspection</li>
                  <li>💵 No Service Fees or Hidden Charges</li>
                </ul>
              </div>
            </div>
          </div>
        </div>
      </section>
      <Footer />
    </main>
  );
}
