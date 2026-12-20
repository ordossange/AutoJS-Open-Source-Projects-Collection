import Image from 'next/image';
import Link from 'next/link';
import styles from './FeaturedCars.module.css';

const cars = [
  {
    id: 1,
    name: 'Toyota Land Cruiser 300',
    year: 2024,
    price: '345,000',
    emi: '5,200',
    km: '0',
    specs: 'GCC Spec',
    transmission: 'Automatic',
    image: '/images/lc300.png',
    badge: 'New Arrival'
  },
  {
    id: 2,
    name: 'Nissan Patrol V8 Titanium',
    year: 2024,
    price: '285,000',
    emi: '4,300',
    km: '1,200',
    specs: 'GCC Spec',
    transmission: 'Automatic',
    image: '/images/patrol.png',
    badge: 'Popular'
  },
  {
    id: 3,
    name: 'Porsche 911 Carrera',
    year: 2024,
    price: '540,000',
    emi: '8,100',
    km: '500',
    specs: 'GCC Spec',
    transmission: 'PDK',
    image: '/images/porsche.png',
    badge: 'Luxury'
  }
];

const FeaturedCars = () => {
  return (
    <section className={styles.section}>
      <div className="container">
        <div className={styles.header}>
          <div>
            <h2 className={styles.title}>Premium <span className={styles.highlight}>Collections</span></h2>
            <p className={styles.subtitle}>Curated selection of quality-inspected vehicles ready for the road.</p>
          </div>
          <Link href="/buy" className={styles.viewAll}>Explore All Cars →</Link>
        </div>
        
        <div className={styles.grid}>
          {cars.map((car) => (
            <div key={car.id} className={styles.card}>
              <div className={styles.imageContainer}>
                <Image 
                  src={car.image} 
                  alt={car.name} 
                  fill 
                  style={{ objectFit: 'cover' }}
                  className={styles.image}
                />
                <div className={styles.badges}>
                  <span className={styles.badge}>{car.badge}</span>
                  <span className={styles.specBadge}>{car.specs}</span>
                </div>
              </div>
              
              <div className={styles.details}>
                <div className={styles.topInfo}>
                  <span className={styles.year}>{car.year}</span>
                  <h3 className={styles.name}>{car.name}</h3>
                </div>
                
                <div className={styles.specsRow}>
                  <div className={styles.spec}>
                    <span className={styles.specIcon}>🛣️</span>
                    <span>{car.km} km</span>
                  </div>
                  <div className={styles.spec}>
                    <span className={styles.specIcon}>⚙️</span>
                    <span>{car.transmission}</span>
                  </div>
                </div>
                
                <div className={styles.divider}></div>
                
                <div className={styles.footerInfo}>
                  <div className={styles.pricing}>
                    <div className={styles.totalPrice}>
                      <span className={styles.currency}>AED</span>
                      <span className={styles.amount}>{car.price}</span>
                    </div>
                    <div className={styles.emiLabel}>
                      EMI: <span className={styles.emiAmount}>AED {car.emi}/mo</span>
                    </div>
                  </div>
                  <button className={styles.actionBtn}>Details</button>
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
};

export default FeaturedCars;
