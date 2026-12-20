'use client';

import { useState } from 'react';
import Link from 'next/link';
import Image from 'next/image';
import styles from './Navbar.module.css';

const Navbar = () => {
  const [isOpen, setIsOpen] = useState(false);

  const toggleMenu = () => setIsOpen(!isOpen);

  return (
    <nav className={`${styles.navbar} glass ${isOpen ? styles.menuOpen : ''}`}>
      <div className={`${styles.container} container`}>
        <Link href="/" className={styles.logo}>
          <Image 
            src="/logo.png" 
            alt="AutoX Logo" 
            width={200} 
            height={60} 
            style={{ objectFit: 'contain' }}
            priority
          />
        </Link>
        
        <div className={`${styles.navContent} ${isOpen ? styles.active : ''}`}>
          <ul className={styles.navLinks}>
            <li><Link href="/buy" onClick={() => setIsOpen(false)}>Buy Car</Link></li>
            <li><Link href="/sell" onClick={() => setIsOpen(false)}>Sell Car</Link></li>
            <li><Link href="/finance" onClick={() => setIsOpen(false)}>Finance</Link></li>
            <li><Link href="/service" onClick={() => setIsOpen(false)}>Service</Link></li>
            <li><Link href="/about" onClick={() => setIsOpen(false)}>About</Link></li>
            <li><Link href="/contact" onClick={() => setIsOpen(false)}>Contact</Link></li>
          </ul>
          
          <div className={styles.actions}>
            <button className={styles.loginBtn}>Login / Signup</button>
            <button className={styles.sellBtn}>List Your Car</button>
          </div>
        </div>

        <button className={styles.hamburger} onClick={toggleMenu} aria-label="Toggle menu">
          <span className={isOpen ? styles.barOpen : ''}></span>
          <span className={isOpen ? styles.barOpen : ''}></span>
          <span className={isOpen ? styles.barOpen : ''}></span>
        </button>
      </div>
    </nav>
  );
};

export default Navbar;
