import Navbar from '@/components/Navbar';
import Footer from '@/components/Footer';
import styles from './service.module.css';

export default function ServicePage() {
  return (
    <main>
      <Navbar />
      <div className={styles.hero}>
        <div className="container">
          <h1>Expert Car <span className={styles.highlight}>Maintenance</span></h1>
          <p>Keep your car running like new with AutoX certified service centers.</p>
        </div>
      </div>

      <section className={styles.servicesSection}>
        <div className="container">
          <div className={styles.grid}>
            <div className={styles.serviceItem}>
              <h3>Oil Change & Tuning</h3>
              <p>Regular maintenance to keep your engine healthy and efficient.</p>
            </div>
            <div className={styles.serviceItem}>
              <h3>Brake & Suspension</h3>
              <p>Complete safety checks and repairs for a smooth, safe ride.</p>
            </div>
            <div className={styles.serviceItem}>
              <h3>A/C Repair</h3>
              <p>Stay cool in the UAE heat with our expert A/C diagnostics.</p>
            </div>
            <div className={styles.serviceItem}>
              <h3>Computer Diagnostics</h3>
              <p>Advanced scanning to identify and fix any electronic issues.</p>
            </div>
            <div className={styles.serviceItem}>
              <h3>Body & Paint</h3>
              <p>Professional restoration and painting to restore your car's look.</p>
            </div>
            <div className={styles.serviceItem}>
              <h3>Car Detailing</h3>
              <p>Deep cleaning and polishing for that showroom finish.</p>
            </div>
          </div>

          <div className={styles.booking}>
            <h2>Book a Service</h2>
            <form className={styles.form}>
              <input type="text" placeholder="Car Model" />
              <input type="tel" placeholder="Mobile Number" />
              <button type="submit">Request Callback</button>
            </form>
          </div>
        </div>
      </section>
      <Footer />
    </main>
  );
}
