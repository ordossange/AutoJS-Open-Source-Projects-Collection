import Link from 'next/link';
import Image from 'next/image';
import styles from './Footer.module.css';

const Footer = () => {
  return (
    <footer className={styles.footer}>
      <div className="container">
        <div className={styles.grid}>
          <div className={styles.brandInfo}>
            <div className={styles.logo}>
              <Image 
                src="/logo.png" 
                alt="AutoX Logo" 
                width={220} 
                height={70} 
                style={{ objectFit: 'contain' }}
              />
            </div>
            <p className={styles.description}>
              The Middle East's most trusted marketplace for premium pre-owned cars. Quality guaranteed, experience redefined.
            </p>
          </div>
          
          <div className={styles.linksColumn}>
            <h3>Buy & Sell</h3>
            <ul>
              <li><Link href="/buy">Buy a Car</Link></li>
              <li><Link href="/sell">Sell Your Car</Link></li>
              <li><Link href="/finance">Finance Options</Link></li>
              <li><Link href="/insurance">Insurance</Link></li>
            </ul>
          </div>
          
          <div className={styles.linksColumn}>
            <h3>Company</h3>
            <ul>
              <li><Link href="/about">About Us</Link></li>
              <li><Link href="/careers">Careers</Link></li>
              <li><Link href="/contact">Contact Us</Link></li>
              <li><Link href="/blog">AutoX Blog</Link></li>
            </ul>
          </div>
          
          <div className={styles.linksColumn}>
            <h3>Contact</h3>
            <p>Seven Seas Hotel - 231, Al Ittihad Rd,</p>
            <p>Al Qusais, Al Nahda 1, Dubai, UAE</p>
            <p>Phone: +971 50 543 9866</p>
            <p>Email: info@autox.ae</p>
          </div>
        </div>
        
        <div className={styles.bottom}>
          <p>© 2024 AutoX AE. All rights reserved.</p>
          <div className={styles.socials}>
            <Link href="https://www.facebook.com/autoxprelovedcars" target="_blank" className={styles.socialIcon}>Facebook</Link>
            <Link href="https://www.instagram.com/autoxprelovedcars/" target="_blank" className={styles.socialIcon}>Instagram</Link>
            <Link href="https://www.linkedin.com/in/autox-preloved-cars-90a662241/" target="_blank" className={styles.socialIcon}>LinkedIn</Link>
          </div>
        </div>
      </div>
    </footer>
  );
};

export default Footer;
