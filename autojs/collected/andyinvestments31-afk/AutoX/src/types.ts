export interface Vehicle {
  id: string;
  title: string;
  name?: string;
  make: string;
  model: string;
  year: number;
  price: number;
  currency?: string;
  mileage: number;
  location: string;
  condition: string;
  isBuyNow: boolean;
  buyNowPrice?: number | null;
  currentBid?: number | null;
  auctionDate?: string | null;
  images: string[];
  status: "AVAILABLE" | "SOLD" | "IN_TRANSIT" | "DELIVERED";
  availability?: "In Stock" | "Reserved" | "Sold" | "Coming Soon";
  damage: string;
  titleStatus: string;
  vin?: string;
  lotNumber?: string;
  stockNumber?: string;
  slug?: string;
  bodyType?: string;
  category?: string;
  type?: string;
  transmission?: string;
  drivetrain?: string;
  fuel?: string;
  featured?: boolean;
  published?: boolean;
  publicationStatus?: "Published" | "Draft" | "Archived";
  description?: string;
  createdAt?: string;
  updatedAt?: string;
  publishedAt?: string;
}

export type EnquiryStatus = "New" | "Contacted" | "Resolved" | "Archived";

export interface Enquiry {
  id?: string;
  name: string;
  email: string;
  phone?: string;
  message: string;
  vehicleId?: string;
  vehicleName?: string;
  itemId?: string;
  itemName?: string;
  itemReference?: string;
  vehicleInfo?: string;
  country?: string;
  preferredContact?: "Email" | "Phone" | "WhatsApp";
  sourceUrl?: string;
  status: EnquiryStatus;
  createdAt: string;
  updatedAt?: string;
}

export interface UserProfile {
  id: string;
  email: string;
  role: "ADMIN" | "USER";
  firstName?: string;
  lastName?: string;
  phone?: string;
  createdAt?: string;
}
