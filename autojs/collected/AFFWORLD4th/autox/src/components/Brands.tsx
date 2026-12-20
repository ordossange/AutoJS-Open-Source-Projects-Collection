import styles from './Brands.module.css';

const brands = [
  { name: 'Toyota', pos: '0% 0%' },
  { name: 'Nissan', pos: '25% 0%' },
  { name: 'Mercedes', pos: '50% 0%' },
  { name: 'BMW', pos: '75% 0%' },
  { name: 'Lexus', pos: '100% 0%' },
  { name: 'Ford', pos: '0% 25%' },
  { name: 'Honda', pos: '25% 25%' },
  { name: 'Hyundai', pos: '50% 25%' },
  { name: 'Audi', pos: '75% 25%' },
  { name: 'Porsche', pos: '100% 25%' },
  { name: 'Land Rover', pos: '0% 50%' },
  { name: 'Tesla', pos: '25% 50%' },
  { name: 'Mitsubishi', pos: '50% 50%' },
  { name: 'Jeep', pos: '75% 50%' },
  { name: 'Chevrolet', pos: '100% 50%' },
  { name: 'Kia', pos: '0% 75%' },
  { name: 'Volvo', pos: '25% 75%' },
  { name: 'Mazda', pos: '50% 75%' },
  { name: 'Subaru', pos: '75% 75%' },
  { name: 'Volkswagen', pos: '100% 75%' },
];

const Brands = () => {
  // Double the brands for infinite loop
  const displayBrands = [...brands, ...brands];

  return (
    <section className={styles.section}>
      <div className={styles.container}>
        <h2 className={styles.title}>Browse by <span className={styles.highlight}>Brands</span></h2>
        <div className={styles.tickerWrapper}>
          <div className={styles.ticker}>
            {displayBrands.map((brand, index) => (
              <div key={`${brand.name}-${index}`} className={styles.brandCard}>
                <div 
                  className={styles.logo} 
                  style={{ backgroundPosition: brand.pos }}
                ></div>
                <span className={styles.brandName}>{brand.name}</span>
              </div>
            ))}
          </div>
        </div>
      </div>
    </section>
  );
};

export default Brands;
