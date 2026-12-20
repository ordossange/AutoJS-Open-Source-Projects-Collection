import Navbar from '@/components/Navbar';
import Footer from '@/components/Footer';
import Image from 'next/image';
import styles from './buy.module.css';

const cars = [
  { id: 1, name: 'Toyota Land Cruiser 300', year: 2024, price: '345,000', emi: '5,200', km: '0', specs: 'GCC Spec', transmission: 'Automatic', image: '/images/lc300.png', badge: 'New Arrival' },
  { id: 2, name: 'Nissan Patrol V8 Titanium', year: 2024, price: '285,000', emi: '4,300', km: '1,200', specs: 'GCC Spec', transmission: 'Automatic', image: '/images/patrol.png', badge: 'Popular' },
  { id: 3, name: 'Porsche 911 Carrera', year: 2024, price: '540,000', emi: '8,100', km: '500', specs: 'GCC Spec', transmission: 'PDK', image: '/images/porsche.png', badge: 'Luxury' },
  { id: 4, name: 'Lexus LX 600 VIP', year: 2024, price: '495,000', emi: '7,400', km: '0', specs: 'GCC Spec', transmission: 'Automatic', image: '/images/lc300.png', badge: 'Premium' },
  { id: 5, name: 'Honda Accord 2.0T', year: 2023, price: '125,000', emi: '1,900', km: '15,000', specs: 'GCC Spec', transmission: 'CVT', image: '/images/patrol.png', badge: 'Best Value' },
  { id: 6, name: 'Mercedes G63 AMG', year: 2024, price: '850,000', emi: '12,800', km: '0', specs: 'GCC Spec', transmission: 'AMG Speedshift', image: '/images/porsche.png', badge: 'Elite' },
];

export default function BuyPage() {
  return (
    <main style={{ background: '#F8F9FA' }}>
      <Navbar />
      
      <div className={styles.pageHeader}>
        <div className="container">
          <span className={styles.kicker}>Dubai's Premium Inventory</span>
          <h1>Find Your Perfect <span className={styles.highlight}>Pre-Loved</span> Car</h1>
          <p>Explore {cars.length}+ quality-inspected vehicles with zero down payment options.</p>
        </div>
      </div>

      <section className={styles.mainSection}>
        <div className="container">
          <div className={styles.layout}>
            {/* Advanced Sidebar Filters */}
            <aside className={styles.sidebar}>
              <div className={styles.filterHeader}>
                <h3>Filters</h3>
                <button className={styles.clearBtn}>Reset All</button>
              </div>
              
              <div className={styles.filterGroup}>
                <label>Search Model</label>
                <div className={styles.searchWrap}>
                  <input type="text" placeholder="e.g. Land Cruiser" className={styles.searchInput} />
                </div>
              </div>

              <div className={styles.filterGroup}>
                <label>Popular Brands</label>
                <div className={styles.checkboxGrid}>
                  {['Toyota', 'Nissan', 'Lexus', 'Mercedes', 'BMW', 'Honda'].map(brand => (
                    <div key={brand} className={styles.checkItem}>
                      <input type="checkbox" id={brand} />
                      <label htmlFor={brand}>{brand}</label>
                    </div>
                  ))}
                </div>
              </div>

              <div className={styles.filterGroup}>
                <label>Budget (AED)</label>
                <input type="range" min="50000" max="1000000" step="10000" className={styles.range} />
                <div className={styles.rangeLabels}>
                  <span>50k</span>
                  <span>1M+</span>
                </div>
              </div>

              <div className={styles.filterGroup}>
                <label>Body Style</label>
                <div className={styles.chipGrid}>
                  {['SUV', 'Sedan', 'Luxury', 'Sports', 'Coupe'].map(style => (
                    <button key={style} className={styles.chip}>{style}</button>
                  ))}
                </div>
              </div>
            </aside>

            {/* Enhanced Listing Content */}
            <div className={styles.content}>
              <div className={styles.toolbar}>
                <div className={styles.countInfo}>
                  <span className={styles.count}>{cars.length}</span> Results found in Dubai
                </div>
                <div className={styles.sortWrap}>
                  <span>Sort by:</span>
                  <select className={styles.sort}>
                    <option>Newest Arrivals</option>
                    <option>Price: Low to High</option>
                    <option>Price: High to Low</option>
                    <option>Kilometers: Lowest</option>
                  </select>
                </div>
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
                        className={styles.carImg}
                      />
                      <div className={styles.topBadges}>
                        <span className={styles.badge}>{car.badge}</span>
                        <span className={styles.specLabel}>{car.specs}</span>
                      </div>
                    </div>
                    
                    <div className={styles.details}>
                      <div className={styles.cardTop}>
                        <span className={styles.year}>{car.year}</span>
                        <h3 className={styles.name}>{car.name}</h3>
                      </div>
                      
                      <div className={styles.specsRow}>
                        <div className={styles.spec}>
                          <span className={styles.sIcon}>🛣️</span>
                          <span>{car.km} km</span>
                        </div>
                        <div className={styles.spec}>
                          <span className={styles.sIcon}>⚙️</span>
                          <span>{car.transmission}</span>
                        </div>
                      </div>
                      
                      <div className={styles.divider}></div>
                      
                      <div className={styles.cardFooter}>
                        <div className={styles.pricing}>
                          <div className={styles.totalPrice}>
                            <span className={styles.curr}>AED</span>
                            <span className={styles.val}>{car.price}</span>
                          </div>
                          <div className={styles.emiBox}>
                            EMI: <span className={styles.emiVal}>AED {car.emi}/mo</span>
                          </div>
                        </div>
                        <button className={styles.viewBtn}>View</button>
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            </div>
          </div>
        </div>
      </section>
      <Footer />
    </main>
  );
}
