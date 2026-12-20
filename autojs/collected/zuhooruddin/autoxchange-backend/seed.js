const mongoose = require('mongoose');
const dotenv = require('dotenv');
const bcrypt = require('bcryptjs');
dotenv.config();

const User = require('./models/User');
const Car = require('./models/Car');
const Bike = require('./models/Bike');
const Blog = require('./models/Blog');

const connectDB = async () => {
  await mongoose.connect(process.env.MONGODB_URI);
  console.log('MongoDB Connected for seeding...');
};

const PAKISTAN_CITIES = ['Karachi', 'Lahore', 'Islamabad', 'Rawalpindi', 'Faisalabad', 'Multan', 'Peshawar', 'Quetta', 'Sialkot', 'Hyderabad'];

const CAR_MAKES = ['Toyota', 'Honda', 'Suzuki', 'Hyundai', 'KIA', 'Mitsubishi', 'Nissan', 'BMW', 'Mercedes-Benz', 'Audi'];
const CAR_MODELS = {
  Toyota: ['Corolla', 'Camry', 'Fortuner', 'Hilux', 'Prado', 'Yaris', 'Revo'],
  Honda: ['Civic', 'City', 'BRV', 'HRV', 'Accord', 'Vezel'],
  Suzuki: ['Alto', 'Swift', 'Cultus', 'WagonR', 'Jimny', 'Vitara'],
  Hyundai: ['Tucson', 'Elantra', 'Sonata', 'Creta', 'Ioniq 5'],
  KIA: ['Sportage', 'Picanto', 'Stonic', 'Sorento', 'Stinger'],
  Mitsubishi: ['Lancer', 'Outlander', 'Eclipse Cross', 'Pajero'],
  Nissan: ['Sunny', 'Dayz', 'X-Trail', 'Patrol', 'Magnite'],
  BMW: ['3 Series', '5 Series', 'X3', 'X5', '7 Series'],
  'Mercedes-Benz': ['C-Class', 'E-Class', 'S-Class', 'GLC', 'GLE'],
  Audi: ['A3', 'A4', 'A6', 'Q3', 'Q5', 'Q7'],
};

const seed = async () => {
  try {
    await connectDB();
    await User.deleteMany();
    await Car.deleteMany();
    await Bike.deleteMany();
    await Blog.deleteMany();

    // Create admin
    const admin = await User.create({
      name: 'AutoXchange Admin',
      email: 'admin@autoxchange.pk',
      password: 'Admin@1234',
      role: 'admin',
      phone: '0300-1234567',
      city: 'Islamabad',
      isVerified: true,
    });

    // Create regular users
    const users = [];
    for (let i = 1; i <= 10; i++) {
      const user = await User.create({
        name: `User ${i}`,
        email: `user${i}@autoxchange.pk`,
        password: 'User@1234',
        phone: `030${i}-1234567`,
        city: PAKISTAN_CITIES[i % PAKISTAN_CITIES.length],
        isVerified: true,
      });
      users.push(user);
    }

    // Create 30 car listings
    const fuelTypes = ['Petrol', 'Diesel', 'Hybrid', 'CNG'];
    const transmissions = ['Automatic', 'Manual', 'CVT'];
    const conditions = ['Used', 'New', 'Certified Pre-Owned'];
    const bodyTypes = ['Sedan', 'SUV', 'Hatchback', 'Wagon'];

    for (let i = 0; i < 30; i++) {
      const make = CAR_MAKES[i % CAR_MAKES.length];
      const models = CAR_MODELS[make];
      const model = models[i % models.length];
      const year = 2015 + (i % 9);
      const price = (500000 + i * 150000) * (0.8 + Math.random() * 0.4);
      const seller = users[i % users.length];
      const city = PAKISTAN_CITIES[i % PAKISTAN_CITIES.length];

      await Car.create({
        title: `${year} ${make} ${model} - ${conditions[i % conditions.length]}`,
        make, model, year,
        price: Math.round(price),
        mileage: i * 8000 + 5000,
        fuelType: fuelTypes[i % fuelTypes.length],
        transmission: transmissions[i % transmissions.length],
        bodyType: bodyTypes[i % bodyTypes.length],
        color: ['White', 'Silver', 'Black', 'Red', 'Blue'][i % 5],
        engineCC: [1000, 1300, 1500, 1800, 2000, 2400][i % 6],
        condition: conditions[i % conditions.length],
        registeredCity: city,
        description: `Well-maintained ${year} ${make} ${model} in excellent condition. Single owner, all documents clear. Full service history available. Features include power steering, air conditioning, central locking, and more.`,
        features: ['Power Steering', 'Air Conditioning', 'Central Locking', 'Power Windows', 'ABS Brakes'],
        images: [`https://source.unsplash.com/800x600/?car,${make.toLowerCase()}&sig=${i}`],
        thumbnail: `https://source.unsplash.com/400x300/?car,${make.toLowerCase()}&sig=${i}`,
        seller: seller._id,
        location: { city, area: 'Main Area' },
        isFeatured: i < 8,
        isActive: true,
        status: 'available',
        views: Math.floor(Math.random() * 500),
      });
    }

    // Create 15 bike listings
    const bikeMakes = ['Honda', 'Yamaha', 'Suzuki', 'United', 'Road Prince', 'Ravi'];
    const bikeModels = { Honda: ['CD 70', 'CD 125', 'CG 125', 'CB 150F', 'CB 300R'], Yamaha: ['YBR 125', 'YBZ 125', 'R1', 'R6'], Suzuki: ['GS 150', 'GR 150', 'Gixxer'], United: ['US 70', 'US 100', 'US 125'], 'Road Prince': ['RP 70', 'RP 125', 'RP 150'], Ravi: ['Wolf 100', 'Piaggio', 'Loader 70'] };
    for (let i = 0; i < 15; i++) {
      const make = bikeMakes[i % bikeMakes.length];
      const models = bikeModels[make] || ['Standard 125'];
      const model = models[i % models.length];
      await Bike.create({
        title: `${2018 + (i % 6)} ${make} ${model}`,
        make, model,
        year: 2018 + (i % 6),
        price: 50000 + i * 20000,
        mileage: i * 3000,
        engineCC: [70, 100, 125, 150, 300][i % 5],
        fuelType: 'Petrol',
        condition: i % 3 === 0 ? 'New' : 'Used',
        color: ['Red', 'Black', 'Blue', 'White'][i % 4],
        bikeType: ['Standard', 'Sports', 'Scooter'][i % 3],
        description: `${make} ${model} in good condition. Low mileage, well-maintained.`,
        images: [`https://source.unsplash.com/800x600/?motorcycle&sig=${i+100}`],
        thumbnail: `https://source.unsplash.com/400x300/?motorcycle&sig=${i+100}`,
        seller: users[i % users.length]._id,
        location: { city: PAKISTAN_CITIES[i % PAKISTAN_CITIES.length], area: 'Main Area' },
        isFeatured: i < 4,
        isActive: true,
        status: 'available',
        views: Math.floor(Math.random() * 200),
      });
    }

    // Create blog posts
    const blogCategories = ['Car Reviews', 'Buying Guide', 'Market Trends', 'Maintenance Tips', 'News'];
    const blogTitles = [
      'Top 10 Cars to Buy in Pakistan in 2025',
      'Complete Guide to Buying a Used Car in Pakistan',
      'Pakistan Car Market Trends: What to Expect in 2025',
      'Essential Car Maintenance Tips for Pakistani Roads',
      'Electric Vehicles Coming to Pakistan: Everything You Need to Know',
      'Toyota Corolla vs Honda Civic: Which is Better for Pakistan?',
      'How to Negotiate Car Price Like a Pro',
      'Best Family Cars Under 30 Lakh in Pakistan',
    ];

    for (let i = 0; i < blogTitles.length; i++) {
      await Blog.create({
        title: blogTitles[i],
        slug: blogTitles[i].toLowerCase().replace(/[^a-z0-9]+/g, '-') + '-' + Date.now() + i,
        excerpt: `Comprehensive guide covering everything you need to know. Read on for expert insights and tips from the AutoXchange PK team.`,
        content: `<h2>Introduction</h2><p>This is a comprehensive guide about ${blogTitles[i]}. Pakistan's automotive market is dynamic and growing...</p><h2>Key Points</h2><p>Understanding the local market is crucial when making any vehicle purchase decision...</p><h2>Conclusion</h2><p>We hope this guide helps you make an informed decision. Visit AutoXchange PK for the latest listings and expert advice.</p>`,
        category: blogCategories[i % blogCategories.length],
        coverImage: `https://source.unsplash.com/1200x600/?car,pakistan&sig=${i+200}`,
        author: admin._id,
        isPublished: true,
        isFeatured: i < 3,
        publishedAt: new Date(Date.now() - i * 86400000 * 3),
        views: Math.floor(Math.random() * 1000),
        tags: ['Pakistan', 'Cars', 'Automotive'],
      });
    }

    console.log('✅ Database seeded successfully!');
    console.log('Admin credentials: admin@autoxchange.pk / Admin@1234');
    console.log('User credentials: user1@autoxchange.pk / User@1234');
    process.exit(0);
  } catch (err) {
    console.error('❌ Seed error:', err);
    process.exit(1);
  }
};

seed();
