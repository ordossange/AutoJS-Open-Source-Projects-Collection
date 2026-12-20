import { collection, doc, writeBatch } from "firebase/firestore";
import { db } from "./firebase";

const SAMPLE_VEHICLE_IMAGES = [
  "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80",
  "https://images.unsplash.com/photo-1580273916550-e323be2ae537?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80",
  "https://images.unsplash.com/photo-1503376760302-86f1e18d6db9?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80",
  "https://images.unsplash.com/photo-1605559424843-9e4c228bf1c2?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80",
  "https://images.unsplash.com/photo-1549399542-7e3f8b79c341?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80",
  "https://images.unsplash.com/photo-1583121274602-3e2820c69888?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80",
  "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80",
  "https://images.unsplash.com/photo-1494976388531-d1058494cdd8?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80",
  "https://images.unsplash.com/photo-1559416523-140ddc3d238c?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80"
];

export async function seedDatabase() {
  const batch = writeBatch(db);

  const makes = ["Toyota", "Honda", "BMW", "Mercedes-Benz", "Ford", "Porsche", "Audi", "Lexus"];
  const models: Record<string, string[]> = {
    "Toyota": ["Camry SE", "Corolla Cross", "RAV4 Hybrid", "Highlander Limited", "Tacoma TRD"],
    "Honda": ["Civic Touring", "Accord Sport", "CR-V EX-L", "Pilot Elite"],
    "BMW": ["330i M Sport", "540i xDrive", "X3 sDrive30i", "X5 M50i", "M4 Competition"],
    "Mercedes-Benz": ["C300 4MATIC", "E450 All-Terrain", "GLC 300", "GLE 53 AMG", "S580"],
    "Ford": ["F-150 Lariat", "Mustang GT Fastback", "Explorer Platinum", "Bronco Badlands"],
    "Porsche": ["911 Carrera S", "Cayenne GTS", "Macan GTS", "Panamera 4S"],
    "Audi": ["A6 Prestige", "Q7 55 TFSI", "Q8 Quattro", "RS6 Avant"],
    "Lexus": ["RX 350 F Sport", "ES 350 Luxury", "GX 460 Premium", "LC 500"]
  };

  const conditions = ["Clean", "Salvage", "Rebuilt"];
  const types = ["Sedan", "SUV", "Truck", "Coupe", "Wagon"];
  const locations = ["Port of Miami, FL", "Port of Los Angeles, CA", "Port of Newark, NY/NJ", "Port of Houston, TX", "Port of Savannah, GA"];

  for (let i = 1; i <= 30; i++) {
    const make = makes[Math.floor(Math.random() * makes.length)];
    const makeModels = models[make] || ["Base Model"];
    const model = makeModels[Math.floor(Math.random() * makeModels.length)];
    const year = 2017 + Math.floor(Math.random() * 8);
    
    const condition = conditions[Math.floor(Math.random() * conditions.length)];
    const isBuyNow = Math.random() > 0.4;
    const price = 12000 + Math.floor(Math.random() * 65000);
    const stockId = `AUTO-${1000 + i}`;
    const lotNum = `LOT${Math.floor(10000000 + Math.random() * 90000000)}`;
    const img1 = SAMPLE_VEHICLE_IMAGES[i % SAMPLE_VEHICLE_IMAGES.length];
    const img2 = SAMPLE_VEHICLE_IMAGES[(i + 1) % SAMPLE_VEHICLE_IMAGES.length];
    
    const vehicleRef = doc(collection(db, "vehicles"));
    
    batch.set(vehicleRef, {
      title: `${year} ${make} ${model}`,
      name: `${year} ${make} ${model}`,
      make,
      model,
      year,
      price,
      currency: "USD",
      mileage: 8000 + Math.floor(Math.random() * 95000),
      vin: `1HGCM826X3A${Math.floor(100000 + Math.random() * 900000)}`,
      lotNumber: lotNum,
      stockNumber: stockId,
      slug: `${year}-${make}-${model}`.toLowerCase().replace(/[^a-z0-9]+/g, "-"),
      location: locations[Math.floor(Math.random() * locations.length)],
      type: types[Math.floor(Math.random() * types.length)],
      bodyType: types[Math.floor(Math.random() * types.length)],
      category: types[Math.floor(Math.random() * types.length)],
      fuel: "Gasoline",
      transmission: "Automatic",
      drivetrain: ["AWD", "FWD", "RWD", "4WD"][Math.floor(Math.random() * 4)],
      condition,
      damage: condition === "Salvage" ? ["Front End Damage", "Rear End Impact", "Side Scrape", "Hail Damage"][Math.floor(Math.random() * 4)] : "Normal Wear / Clean Run & Drive",
      titleStatus: condition === "Salvage" ? "Salvage Title - Export Ready" : "Clean Title - Direct Export",
      isBuyNow,
      buyNowPrice: isBuyNow ? price + 1800 : null,
      currentBid: !isBuyNow ? price - 2500 : null,
      auctionDate: new Date(Date.now() + (i * 86400000 * 2)).toISOString(),
      images: [img1, img2],
      status: "AVAILABLE",
      availability: "In Stock",
      featured: i <= 6,
      published: true,
      publicationStatus: "Published",
      description: `Pristine ${year} ${make} ${model} sourced directly from North American dealer exchanges. Full mechanical telemetry verified and complete export title chain in order. Available for immediate ocean containerization or Ro-Ro transit.`,
      createdAt: new Date().toISOString(),
      updatedAt: new Date().toISOString(),
      publishedAt: new Date().toISOString()
    });
  }

  await batch.commit();
  console.log("Database seeded with rich vehicle records.");
}
