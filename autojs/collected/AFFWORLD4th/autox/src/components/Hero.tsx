import styles from './Hero.module.css';

const Hero = () => {
  return (
    <section className={styles.hero}>
      <div className={styles.overlay}></div>
      <div className={`${styles.container} container`}>
        <div className={styles.content}>
          <h1 className={styles.title}>
            Drive Your Dream Car with <span className={styles.highlight}>Zero Down Payment</span>
          </h1>
          <p className={styles.subtitle}>
            Without Bank Finance – Applicable for all cars. At AutoX, we believe owning a car should be simple, affordable, and stress-free.
          </p>
          
          <div className={styles.searchBox}>
            <div className={styles.searchInputs}>
              <div className={styles.inputGroup}>
                <label>Find Your Dream Car</label>
                <input type="text" placeholder="e.g. Toyota Land Cruiser" />
              </div>
              <div className={styles.divider}></div>
              <div className={styles.inputGroup}>
                <label>Budget</label>
                <select defaultValue="">
                  <option value="" disabled>Select Budget</option>
                  <option value="50k">Under 50,000 AED</option>
                  <option value="100k">50k - 100k AED</option>
                  <option value="200k">100k - 200k AED</option>
                  <option value="plus">200k+ AED</option>
                </select>
              </div>
            </div>
            <button className={styles.searchBtn}>Search Cars</button>
          </div>
          
          <div className={styles.stats}>
            <div className={styles.statItem}>
              <span className={styles.statNumber}>5000+</span>
              <span className={styles.statLabel}>Cars Available</span>
            </div>
            <div className={styles.statItem}>
              <span className={styles.statNumber}>150+</span>
              <span className={styles.statLabel}>Quality Checks</span>
            </div>
            <div className={styles.statItem}>
              <span className={styles.statNumber}>7-Day</span>
              <span className={styles.statLabel}>Money Back</span>
            </div>
          </div>
        </div>
      </div>
    </section>
  );
};

export default Hero;
