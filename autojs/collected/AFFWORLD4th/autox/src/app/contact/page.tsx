import Navbar from '@/components/Navbar';
import Footer from '@/components/Footer';
import styles from './contact.module.css';

export default function ContactPage() {
  return (
    <main>
      <Navbar />
      <div className={styles.hero}>
        <div className="container">
          <h1>Get in <span className={styles.highlight}>Touch</span></h1>
          <p>We're here to help you drive your dream car. Reach out to us today.</p>
        </div>
      </div>

      <section className={styles.contactSection}>
        <div className="container">
          <div className={styles.layout}>
            <div className={styles.info}>
              <h2>Contact Information</h2>
              <div className={styles.infoItem}>
                <span>📍</span>
                <p>Seven Seas Hotel - 231, Al Ittihad Rd, Al Qusais, Al Nahda 1, Dubai, UAE</p>
              </div>
              <div className={styles.infoItem}>
                <span>📞</span>
                <div className={styles.phoneList}>
                  <p><strong>General:</strong> +971 50 543 9866</p>
                  <p><strong>Sales:</strong> +971 52 362 7151</p>
                  <p><strong>Office:</strong> +971 04 558 2805</p>
                </div>
              </div>
              <div className={styles.infoItem}>
                <span>✉️</span>
                <p>info@autox.ae</p>
              </div>
              <div className={styles.infoItem}>
                <span>⏰</span>
                <div className={styles.hours}>
                  <p><strong>Mon - Fri:</strong> 11:00 AM – 8:00 PM</p>
                  <p><strong>Sat:</strong> 11:00 AM – 4:00 PM</p>
                  <p><strong>Sun:</strong> Closed</p>
                </div>
              </div>
              
              <div className={styles.map}>
                <iframe 
                  src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3607.4116484307527!2d55.357207711440074!3d25.2852289!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x3e5f5da3998df631%3A0x936bea5f7d091be1!2sSeven%20Seas%20Hotel%20Dubai%20Airport!5e0!3m2!1sen!2sae!4v1715801028000!5m2!1sen!2sae" 
                  width="100%" 
                  height="450" 
                  style={{ border: 0, borderRadius: '20px' }} 
                  allowFullScreen={true} 
                  loading="lazy" 
                  referrerPolicy="no-referrer-when-downgrade"
                  title="Seven Seas Hotel Dubai Airport Location"
                ></iframe>
                <div className={styles.mapLink}>
                  <a href="https://www.google.com/maps/place/Seven+Seas+Hotel+Dubai+Airport/@25.2852241,55.3597826,17z" target="_blank" rel="noopener noreferrer">
                    View on Google Maps
                  </a>
                </div>
              </div>
            </div>

            <div className={styles.formCard}>
              <h2>Send a Message</h2>
              <form>
                <div className={styles.inputGroup}>
                  <label>Full Name</label>
                  <input type="text" placeholder="Your Name" />
                </div>
                <div className={styles.inputGroup}>
                  <label>Email Address</label>
                  <input type="email" placeholder="Your Email" />
                </div>
                <div className={styles.inputGroup}>
                  <label>Message</label>
                  <textarea placeholder="How can we help you?"></textarea>
                </div>
                <button type="submit" className={styles.submitBtn}>Send Message</button>
              </form>
            </div>
          </div>
        </div>
      </section>
      <Footer />
    </main>
  );
}
