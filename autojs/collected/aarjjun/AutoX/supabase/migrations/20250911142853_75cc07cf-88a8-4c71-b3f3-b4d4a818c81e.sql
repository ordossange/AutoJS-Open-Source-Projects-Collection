-- AutoX Car Rental Platform - Complete Database Schema
-- All tables, enums, RLS policies, functions, and triggers in one migration

-- Enable UUID extension
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Create enums for various categorical data
CREATE TYPE fuel_type AS ENUM ('petrol', 'diesel', 'electric', 'hybrid', 'cng');
CREATE TYPE transmission_type AS ENUM ('manual', 'automatic', 'cvt');
CREATE TYPE booking_status AS ENUM ('pending', 'confirmed', 'active', 'completed', 'cancelled', 'rejected');
CREATE TYPE payment_status AS ENUM ('pending', 'completed', 'failed', 'refunded');
CREATE TYPE damage_severity AS ENUM ('none', 'minor', 'moderate', 'severe');
CREATE TYPE user_role AS ENUM ('user', 'admin');
CREATE TYPE verification_status AS ENUM ('pending', 'verified', 'rejected');

-- Users profiles table (extends Supabase auth.users)
CREATE TABLE profiles (
    id UUID PRIMARY KEY REFERENCES auth.users(id) ON DELETE CASCADE,
    full_name TEXT NOT NULL,
    phone TEXT,
    license_number TEXT,
    date_of_birth DATE,
    bio TEXT,
    avatar_url TEXT,
    is_verified BOOLEAN DEFAULT FALSE,
    verification_status verification_status DEFAULT 'pending',
    total_rides INTEGER DEFAULT 0,
    total_rentals INTEGER DEFAULT 0,
    ride_points INTEGER DEFAULT 0,
    average_rating DECIMAL(3,2) DEFAULT 0.0,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

-- Cars table
CREATE TABLE cars (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    owner_id UUID NOT NULL REFERENCES profiles(id) ON DELETE CASCADE,
    name TEXT NOT NULL,
    brand TEXT NOT NULL,
    model TEXT NOT NULL,
    year INTEGER NOT NULL CHECK (year >= 1990 AND year <= EXTRACT(YEAR FROM CURRENT_DATE) + 1),
    fuel_type fuel_type NOT NULL,
    transmission transmission_type NOT NULL,
    seats INTEGER NOT NULL CHECK (seats >= 2 AND seats <= 12),
    price_per_day DECIMAL(10,2) NOT NULL CHECK (price_per_day > 0),
    description TEXT,
    location TEXT NOT NULL,
    latitude DECIMAL(10,8),
    longitude DECIMAL(11,8),
    mileage INTEGER DEFAULT 0,
    license_plate TEXT UNIQUE,
    color TEXT,
    is_available BOOLEAN DEFAULT TRUE,
    is_verified BOOLEAN DEFAULT FALSE,
    verification_status verification_status DEFAULT 'pending',
    total_bookings INTEGER DEFAULT 0,
    average_rating DECIMAL(3,2) DEFAULT 0.0,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

-- Car images table
CREATE TABLE car_images (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    car_id UUID NOT NULL REFERENCES cars(id) ON DELETE CASCADE,
    image_url TEXT NOT NULL,
    is_primary BOOLEAN DEFAULT FALSE,
    upload_date TIMESTAMPTZ DEFAULT NOW()
);

-- Bookings table
CREATE TABLE bookings (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    car_id UUID NOT NULL REFERENCES cars(id) ON DELETE CASCADE,
    renter_id UUID NOT NULL REFERENCES profiles(id) ON DELETE CASCADE,
    owner_id UUID NOT NULL REFERENCES profiles(id) ON DELETE CASCADE,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL CHECK (end_date >= start_date),
    total_days INTEGER GENERATED ALWAYS AS (end_date - start_date + 1) STORED,
    price_per_day DECIMAL(10,2) NOT NULL,
    total_amount DECIMAL(10,2) GENERATED ALWAYS AS (price_per_day * (end_date - start_date + 1)) STORED,
    status booking_status DEFAULT 'pending',
    pickup_location TEXT,
    dropoff_location TEXT,
    special_requests TEXT,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW(),
    confirmed_at TIMESTAMPTZ,
    cancelled_at TIMESTAMPTZ,
    cancellation_reason TEXT,
    
    -- Ensure no double booking for same dates
    CONSTRAINT no_overlapping_bookings EXCLUDE USING gist (
        car_id WITH =,
        daterange(start_date, end_date, '[]') WITH &&
    ) WHERE (status IN ('confirmed', 'active'))
);

-- Payments table
CREATE TABLE payments (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    booking_id UUID NOT NULL REFERENCES bookings(id) ON DELETE CASCADE,
    amount DECIMAL(10,2) NOT NULL,
    payment_method TEXT, -- 'credit_card', 'debit_card', 'upi', 'wallet', etc.
    transaction_id TEXT,
    status payment_status DEFAULT 'pending',
    payment_date TIMESTAMPTZ,
    refund_amount DECIMAL(10,2) DEFAULT 0,
    late_penalty DECIMAL(10,2) DEFAULT 0,
    platform_fee DECIMAL(10,2) DEFAULT 0,
    owner_payout DECIMAL(10,2),
    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW()
);

-- Reviews table (for both cars and users)
CREATE TABLE reviews (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    booking_id UUID NOT NULL REFERENCES bookings(id) ON DELETE CASCADE,
    reviewer_id UUID NOT NULL REFERENCES profiles(id) ON DELETE CASCADE,
    reviewee_id UUID NOT NULL REFERENCES profiles(id) ON DELETE CASCADE,
    car_id UUID NOT NULL REFERENCES cars(id) ON DELETE CASCADE,
    rating INTEGER NOT NULL CHECK (rating >= 1 AND rating <= 5),
    comment TEXT,
    review_type TEXT NOT NULL CHECK (review_type IN ('car_review', 'renter_review', 'owner_review')),
    is_anonymous BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    
    -- Ensure one review per booking per type
    UNIQUE(booking_id, reviewer_id, review_type)
);

-- Damage reports table
CREATE TABLE damage_reports (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    booking_id UUID NOT NULL REFERENCES bookings(id) ON DELETE CASCADE,
    reported_by UUID NOT NULL REFERENCES profiles(id) ON DELETE CASCADE,
    car_id UUID NOT NULL REFERENCES cars(id) ON DELETE CASCADE,
    damage_description TEXT NOT NULL,
    damage_severity damage_severity DEFAULT 'minor',
    estimated_cost DECIMAL(10,2),
    before_images TEXT[], -- Array of image URLs
    after_images TEXT[], -- Array of image URLs
    is_resolved BOOLEAN DEFAULT FALSE,
    resolution_notes TEXT,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    resolved_at TIMESTAMPTZ
);

-- User badges/achievements table
CREATE TABLE user_badges (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID NOT NULL REFERENCES profiles(id) ON DELETE CASCADE,
    badge_type TEXT NOT NULL, -- 'super_renter', 'trusted_owner', 'eco_warrior', etc.
    badge_name TEXT NOT NULL,
    badge_description TEXT,
    earned_at TIMESTAMPTZ DEFAULT NOW(),
    is_active BOOLEAN DEFAULT TRUE,
    
    UNIQUE(user_id, badge_type)
);

-- Maintenance reminders table
CREATE TABLE maintenance_reminders (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    car_id UUID NOT NULL REFERENCES cars(id) ON DELETE CASCADE,
    owner_id UUID NOT NULL REFERENCES profiles(id) ON DELETE CASCADE,
    reminder_type TEXT NOT NULL, -- 'oil_change', 'tire_rotation', 'insurance_renewal', etc.
    due_date DATE NOT NULL,
    is_completed BOOLEAN DEFAULT FALSE,
    notes TEXT,
    created_at TIMESTAMPTZ DEFAULT NOW(),
    completed_at TIMESTAMPTZ
);

-- Notifications table
CREATE TABLE notifications (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID NOT NULL REFERENCES profiles(id) ON DELETE CASCADE,
    title TEXT NOT NULL,
    message TEXT NOT NULL,
    type TEXT NOT NULL, -- 'booking', 'payment', 'review', 'maintenance', etc.
    is_read BOOLEAN DEFAULT FALSE,
    action_url TEXT,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

-- Enable Row Level Security on all tables
ALTER TABLE profiles ENABLE ROW LEVEL SECURITY;
ALTER TABLE cars ENABLE ROW LEVEL SECURITY;
ALTER TABLE car_images ENABLE ROW LEVEL SECURITY;
ALTER TABLE bookings ENABLE ROW LEVEL SECURITY;
ALTER TABLE payments ENABLE ROW LEVEL SECURITY;
ALTER TABLE reviews ENABLE ROW LEVEL SECURITY;
ALTER TABLE damage_reports ENABLE ROW LEVEL SECURITY;
ALTER TABLE user_badges ENABLE ROW LEVEL SECURITY;
ALTER TABLE maintenance_reminders ENABLE ROW LEVEL SECURITY;
ALTER TABLE notifications ENABLE ROW LEVEL SECURITY;

-- RLS Policies

-- Profiles policies
CREATE POLICY "Public profiles are viewable by everyone" ON profiles FOR SELECT USING (true);
CREATE POLICY "Users can insert their own profile" ON profiles FOR INSERT WITH CHECK (auth.uid() = id);
CREATE POLICY "Users can update their own profile" ON profiles FOR UPDATE USING (auth.uid() = id);

-- Cars policies
CREATE POLICY "Cars are viewable by everyone" ON cars FOR SELECT USING (true);
CREATE POLICY "Owners can insert their own cars" ON cars FOR INSERT WITH CHECK (auth.uid() = owner_id);
CREATE POLICY "Owners can update their own cars" ON cars FOR UPDATE USING (auth.uid() = owner_id);
CREATE POLICY "Owners can delete their own cars" ON cars FOR DELETE USING (auth.uid() = owner_id);

-- Car images policies
CREATE POLICY "Car images are viewable by everyone" ON car_images FOR SELECT USING (true);
CREATE POLICY "Car owners can manage their car images" ON car_images FOR ALL USING (
    EXISTS(SELECT 1 FROM cars WHERE cars.id = car_images.car_id AND cars.owner_id = auth.uid())
);

-- Bookings policies
CREATE POLICY "Users can view their own bookings" ON bookings FOR SELECT USING (
    auth.uid() = renter_id OR auth.uid() = owner_id
);
CREATE POLICY "Renters can create bookings" ON bookings FOR INSERT WITH CHECK (auth.uid() = renter_id);
CREATE POLICY "Involved parties can update bookings" ON bookings FOR UPDATE USING (
    auth.uid() = renter_id OR auth.uid() = owner_id
);

-- Payments policies
CREATE POLICY "Users can view their related payments" ON payments FOR SELECT USING (
    EXISTS(SELECT 1 FROM bookings WHERE bookings.id = payments.booking_id 
           AND (bookings.renter_id = auth.uid() OR bookings.owner_id = auth.uid()))
);

-- Reviews policies
CREATE POLICY "Reviews are viewable by everyone" ON reviews FOR SELECT USING (true);
CREATE POLICY "Users can create reviews for their bookings" ON reviews FOR INSERT WITH CHECK (
    auth.uid() = reviewer_id AND 
    EXISTS(SELECT 1 FROM bookings WHERE bookings.id = reviews.booking_id 
           AND (bookings.renter_id = auth.uid() OR bookings.owner_id = auth.uid()))
);

-- Damage reports policies
CREATE POLICY "Involved parties can view damage reports" ON damage_reports FOR SELECT USING (
    EXISTS(SELECT 1 FROM bookings WHERE bookings.id = damage_reports.booking_id 
           AND (bookings.renter_id = auth.uid() OR bookings.owner_id = auth.uid()))
);
CREATE POLICY "Involved parties can create damage reports" ON damage_reports FOR INSERT WITH CHECK (
    auth.uid() = reported_by AND
    EXISTS(SELECT 1 FROM bookings WHERE bookings.id = damage_reports.booking_id 
           AND (bookings.renter_id = auth.uid() OR bookings.owner_id = auth.uid()))
);

-- User badges policies
CREATE POLICY "Badges are viewable by everyone" ON user_badges FOR SELECT USING (true);

-- Maintenance reminders policies
CREATE POLICY "Car owners can manage their maintenance reminders" ON maintenance_reminders FOR ALL USING (
    auth.uid() = owner_id
);

-- Notifications policies
CREATE POLICY "Users can view their own notifications" ON notifications FOR SELECT USING (auth.uid() = user_id);
CREATE POLICY "Users can update their own notifications" ON notifications FOR UPDATE USING (auth.uid() = user_id);

-- Functions and Triggers

-- Function to handle new user registration
CREATE OR REPLACE FUNCTION handle_new_user()
RETURNS TRIGGER AS $$
BEGIN
    INSERT INTO profiles (id, full_name)
    VALUES (NEW.id, COALESCE(NEW.raw_user_meta_data->>'full_name', 'New User'));
    RETURN NEW;
END;
$$ LANGUAGE plpgsql SECURITY DEFINER;

-- Trigger for new user registration
CREATE TRIGGER on_auth_user_created
    AFTER INSERT ON auth.users
    FOR EACH ROW EXECUTE FUNCTION handle_new_user();

-- Function to update updated_at timestamp
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = NOW();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Add updated_at triggers to relevant tables
CREATE TRIGGER update_profiles_updated_at BEFORE UPDATE ON profiles
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_cars_updated_at BEFORE UPDATE ON cars
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_bookings_updated_at BEFORE UPDATE ON bookings
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_payments_updated_at BEFORE UPDATE ON payments
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- Function to update car ratings
CREATE OR REPLACE FUNCTION update_car_rating()
RETURNS TRIGGER AS $$
BEGIN
    UPDATE cars SET 
        average_rating = (
            SELECT COALESCE(AVG(rating::DECIMAL), 0)
            FROM reviews 
            WHERE car_id = NEW.car_id AND review_type = 'car_review'
        )
    WHERE id = NEW.car_id;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Trigger to update car ratings when reviews are added
CREATE TRIGGER update_car_rating_trigger
    AFTER INSERT OR UPDATE ON reviews
    FOR EACH ROW EXECUTE FUNCTION update_car_rating();

-- Function to update user ratings
CREATE OR REPLACE FUNCTION update_user_rating()
RETURNS TRIGGER AS $$
BEGIN
    -- Update reviewee's rating
    UPDATE profiles SET 
        average_rating = (
            SELECT COALESCE(AVG(rating::DECIMAL), 0)
            FROM reviews 
            WHERE reviewee_id = NEW.reviewee_id
        )
    WHERE id = NEW.reviewee_id;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Trigger to update user ratings when reviews are added
CREATE TRIGGER update_user_rating_trigger
    AFTER INSERT OR UPDATE ON reviews
    FOR EACH ROW EXECUTE FUNCTION update_user_rating();

-- Create storage bucket for car images
INSERT INTO storage.buckets (id, name, public) VALUES ('car-images', 'car-images', true);

-- Storage policies for car images
CREATE POLICY "Car images are publicly accessible"
    ON storage.objects FOR SELECT
    USING (bucket_id = 'car-images');

CREATE POLICY "Authenticated users can upload car images"
    ON storage.objects FOR INSERT
    WITH CHECK (bucket_id = 'car-images' AND auth.role() = 'authenticated');

CREATE POLICY "Users can update their own car images"
    ON storage.objects FOR UPDATE
    USING (bucket_id = 'car-images' AND auth.uid()::text = (storage.foldername(name))[1]);

CREATE POLICY "Users can delete their own car images"
    ON storage.objects FOR DELETE
    USING (bucket_id = 'car-images' AND auth.uid()::text = (storage.foldername(name))[1]);