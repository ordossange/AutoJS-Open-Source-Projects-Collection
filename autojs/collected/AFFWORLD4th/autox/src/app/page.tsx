import Navbar from '@/components/Navbar';
import Hero from '@/components/Hero';
import Brands from '@/components/Brands';
import FeaturedCars from '@/components/FeaturedCars';
import Footer from '@/components/Footer';
import Image from 'next/image';
import Link from 'next/link';
import styles from './home.module.css';

export default function Home() {
  return (
    <main style={{ overflowX: 'hidden', width: '100%' }}>
      <Navbar />
      <Hero />

      {/* Trust Badges Bar */}
      <div className={styles.trustBar}>
        <div className={`container ${styles.trustContainer}`}>
          {['Zero Down Payment', 'No Hidden Charges', 'Bank Finance Specialists', '150+ Point Inspection'].map((text, i) => (
            <div key={i} className={styles.trustItem}>
              <span className={styles.trustIcon}>✓</span> {text}
            </div>
          ))}
        </div>
      </div>

      <FeaturedCars />

      {/* Story Section: The AutoX Difference */}
      <section className={styles.storySection}>
        <div className="container">
          <div className={styles.storyGrid}>
            <div>
              <Image 
                src="/images/showroom.png" 
                alt="AutoX Showroom" 
                width={800} 
                height={500} 
                className={styles.storyImage}
              />
            </div>
            <div>
              <h2 className={styles.storyTitle}>
                Dubai's Most Trusted <br /> <span className={styles.highlight}>Pre-Owned</span> Destination
              </h2>
              <p className={styles.storyText}>
                At AutoX, we don't just sell cars; we deliver confidence. Every vehicle in our 5,000+ sq.ft showroom is hand-picked and refurbished to meet the highest UAE standards.
              </p>
              <div className={styles.storyPoints}>
                <div className={styles.point}>
                  <div className={styles.pointNum}>1</div>
                  <p className={styles.pointText}>Certified In-House Inspections</p>
                </div>
                <div className={styles.point}>
                  <div className={styles.pointNum}>2</div>
                  <p className={styles.pointText}>Seamless Bank & RTA Logistics</p>
                </div>
                <div className={styles.point}>
                  <div className={styles.pointNum}>3</div>
                  <p className={styles.pointText}>Transparent Dual-Pricing Model</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>

      <Brands />

      {/* How It Works Section */}
      <section className={styles.howSection}>
        <div className="container">
          <h2 className={styles.howTitle}>The <span className={styles.highlight}>AutoX</span> Experience</h2>
          <div className={styles.howGrid}>
            <div className={styles.howCard}>
              <h3 className={styles.cardTitle}>Buying a Car?</h3>
              <div className={styles.stepList}>
                <div className={styles.step}>
                  <span className={styles.stepIcon}>🔍</span>
                  <div>
                    <h4 className={styles.stepHead}>Browse Online</h4>
                    <p className={styles.stepDesc}>Explore our verified collection from the comfort of your home.</p>
                  </div>
                </div>
                <div className={styles.step}>
                  <span className={styles.stepIcon}>💳</span>
                  <div>
                    <h4 className={styles.stepHead}>Get Financed</h4>
                    <p className={styles.stepDesc}>Zero down payment and quick bank approvals handled by us.</p>
                  </div>
                </div>
                <div className={styles.step}>
                  <span className={styles.stepIcon}>🔑</span>
                  <div>
                    <h4 className={styles.stepHead}>Drive Home</h4>
                    <p className={styles.stepDesc}>Pick up your keys or get your car delivered to your doorstep.</p>
                  </div>
                </div>
              </div>
              <Link href="/buy" className={`${styles.howBtn} ${styles.buyBtn}`}>Find Your Car</Link>
            </div>

            <div className={styles.howCard}>
              <h3 className={styles.cardTitle}>Selling a Car?</h3>
              <div className={styles.stepList}>
                <div className={styles.step}>
                  <span className={styles.stepIcon}>📝</span>
                  <div>
                    <h4 className={styles.stepHead}>Get Valuation</h4>
                    <p className={styles.stepDesc}>Submit your car details and get an instant estimated price.</p>
                  </div>
                </div>
                <div className={styles.step}>
                  <span className={styles.stepIcon}>🛠️</span>
                  <div>
                    <h4 className={styles.stepHead}>Free Inspection</h4>
                    <p className={styles.stepDesc}>Our experts visit you for a quick 30-minute evaluation.</p>
                  </div>
                </div>
                <div className={styles.step}>
                  <span className={styles.stepIcon}>💵</span>
                  <div>
                    <h4 className={styles.stepHead}>Instant Cash</h4>
                    <p className={styles.stepDesc}>We buy your car on the spot and handle all RTA transfers.</p>
                  </div>
                </div>
              </div>
              <Link href="/sell" className={`${styles.howBtn} ${styles.sellBtn}`}>Sell My Car</Link>
            </div>
          </div>
        </div>
      </section>

      {/* Testimonials */}
      <section className={styles.testimonialSection}>
        <div className="container">
          <h2 className={styles.testimonialTitle}>Loved by <span className={styles.highlight}>Dubai's</span> Drivers</h2>
          <div className={styles.testimonialGrid}>
            {[
              { name: 'Ahmed S.', comment: "AutoX made my first car purchase in Dubai incredibly easy. The zero down payment option is a life-saver!", rating: 5 },
              { name: 'Sarah M.', comment: "Sold my car to them in less than an hour. Transparent pricing and very professional staff.", rating: 5 },
              { name: 'John D.', comment: "Excellent service from start to finish. The team handled all the bank and RTA paperwork perfectly.", rating: 5 },
            ].map((t, i) => (
              <div key={i} className={styles.testimonialCard}>
                <div className={styles.stars}>★★★★★</div>
                <p className={styles.comment}>"{t.comment}"</p>
                <p className={styles.author}>{t.name}</p>
              </div>
            ))}
          </div>
        </div>
      </section>

      <Footer />
    </main>
  );
}
