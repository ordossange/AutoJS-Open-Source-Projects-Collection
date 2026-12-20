import Navbar from '@/components/Navbar';
import Footer from '@/components/Footer';
import Image from 'next/image';
import Link from 'next/link';
import styles from './about.module.css';

export default function AboutPage() {
  return (
    <main className={styles.main}>
      <Navbar />
      
      {/* Premium Hero Section */}
      <div className={styles.hero}>
        <div className="container">
          <span className={styles.kicker}>Welcome to the Future of Car Ownership</span>
          <h1>Revolutionizing the Way Dubai <span className={styles.highlight}>Drives</span></h1>
          <p className={styles.heroSubtitle}>
            At AutoX, we're not just selling cars; we're building a community of empowered car owners through transparency, quality, and innovation.
          </p>
        </div>
      </div>

      {/* Story Section with High-Quality Visual */}
      <section className={styles.storySection}>
        <div className="container">
          <div className={styles.storyGrid}>
            <div className={styles.storyContent}>
              <h2 className={styles.sectionTitle}>Our <span className={styles.highlight}>Story</span></h2>
              <p className={styles.leadText}>
                Founded in the heart of Dubai, AutoX emerged from a simple observation: the path to car ownership in the UAE was often blocked by high upfront costs and a lack of transparency.
              </p>
              <p>
                We set out to change that. By pioneering the **Zero Down Payment** model and implementing a **100% rigorous quality check** system, we've helped thousands of residents move from renting to owning their dream assets. 
              </p>
              <p>
                Every vehicle in our showroom is more than just a listing—it's a promise of reliability, refurbished to its peak condition by our team of expert technicians.
              </p>
              <div className={styles.statsGrid}>
                <div className={styles.statItem}>
                  <span className={styles.statNumber}>10k+</span>
                  <span className={styles.statLabel}>Happy Drivers</span>
                </div>
                <div className={styles.statItem}>
                  <span className={styles.statNumber}>500+</span>
                  <span className={styles.statLabel}>Cars in Stock</span>
                </div>
                <div className={styles.statItem}>
                  <span className={styles.statNumber}>150+</span>
                  <span className={styles.statLabel}>Quality Checks</span>
                </div>
              </div>
            </div>
            <div className={styles.storyImage}>
              <Image 
                src="/images/about_quality.png" 
                alt="Expert Inspection" 
                width={600} 
                height={600} 
                className={styles.roundedImage}
              />
              <div className={styles.imageOverlayCard}>
                <h4>Unmatched Quality</h4>
                <p>Every car is inspected with state-of-the-art diagnostics.</p>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* The Pillars Section */}
      <section className={styles.pillarsSection}>
        <div className="container">
          <h2 className={styles.centerTitle}>Why <span className={styles.highlight}>AutoX</span> Stands Apart</h2>
          <div className={styles.pillarsGrid}>
            <div className={styles.pillarCard}>
              <div className={styles.pillarIcon}>💎</div>
              <h3>Zero Down Payment</h3>
              <p>We believe financial barriers shouldn't stop you from driving. Our in-house financing makes ownership a reality for everyone.</p>
            </div>
            <div className={styles.pillarCard}>
              <div className={styles.pillarIcon}>🛡️</div>
              <h3>RTA & Insurance</h3>
              <p>We handle the headache of paperwork. From RTA transfers to insurance assistance, we've got you covered.</p>
            </div>
            <div className={styles.pillarCard}>
              <div className={styles.pillarIcon}>🚗</div>
              <h3>Refurbished to New</h3>
              <p>We don't just 'check' cars; we restore them. Every AutoX car feels like it just rolled off the assembly line.</p>
            </div>
          </div>
        </div>
      </section>

      {/* Logistics & Support Section */}
      <section className={styles.logisticsSection}>
        <div className="container">
          <div className={styles.logisticsBox}>
            <div className={styles.logisticsHeader}>
              <h2>Full Logistics & <span className={styles.highlight}>Support</span></h2>
              <p>From the moment you step in to long after you drive away, our team is with you.</p>
            </div>
            <div className={styles.logisticsList}>
              <div className={styles.logisticsItem}>
                <div className={styles.liIcon}>✓</div>
                <div>
                  <h4>Document Management</h4>
                  <p>Comprehensive handling of all bank and RTA documentation.</p>
                </div>
              </div>
              <div className={styles.logisticsItem}>
                <div className={styles.liIcon}>✓</div>
                <div>
                  <h4>Insurance Comparison</h4>
                  <p>Finding you the best rates from the UAE's top insurance providers.</p>
                </div>
              </div>
              <div className={styles.logisticsItem}>
                <div className={styles.liIcon}>✓</div>
                <div>
                  <h4>Post-Sale Maintenance</h4>
                  <p>Exclusive service packages to keep your car in top shape.</p>
                </div>
              </div>
              <div className={styles.logisticsItem}>
                <div className={styles.liIcon}>✓</div>
                <div>
                  <h4>Trade-In Guarantee</h4>
                  <p>Hassle-free upgrades when you're ready for your next AutoX car.</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className={styles.ctaSection}>
        <div className="container">
          <div className={styles.ctaCard}>
            <h2>Ready to Build Your <span className={styles.highlight}>Asset</span>?</h2>
            <p>Don't rent. Own. Join thousands of happy AutoX owners today.</p>
            <div className={styles.ctaBtns}>
              <Link href="/buy" className={styles.primaryBtn}>Browse Collection</Link>
              <Link href="/contact" className={styles.secondaryBtn}>Visit Our Showroom</Link>
            </div>
          </div>
        </div>
      </section>

      <Footer />
    </main>
  );
}
