-- ============================================================================
-- Autoxpor Clone - PostgreSQL 16 schema (M1)
-- Target DB : autoxpor   (created separately: CREATE DATABASE autoxpor;)
-- Conventions: bigint ids; money in integer cents; UTC timestamps;
--              soft-delete column deleted; jsonb for arrays/objects.
-- Run: psql -h 127.0.0.1 -U postgres -d autoxpor -f schema.sql
-- ============================================================================

CREATE EXTENSION IF NOT EXISTS pgcrypto;
CREATE EXTENSION IF NOT EXISTS pg_trgm;

-- All timestamps are stored as UTC wall-clock time (timestamp without time zone).
SET timezone = 'UTC';

-- ---------------------------------------------------------------------------
-- 1. Accounts & users
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS users (
    id            BIGSERIAL PRIMARY KEY,
    email         VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    first_name    VARCHAR(100) NOT NULL DEFAULT '',
    last_name     VARCHAR(100) NOT NULL DEFAULT '',
    country       VARCHAR(100) DEFAULT '',
    phone         VARCHAR(50) DEFAULT '',
    roles         JSONB        NOT NULL DEFAULT '["customer"]'::jsonb,
    avatar_url    VARCHAR(500),
    status        VARCHAR(20)  NOT NULL DEFAULT 'active',
    created_at    TIMESTAMP  NOT NULL DEFAULT now(),
    updated_at    TIMESTAMP  NOT NULL DEFAULT now(),
    created_by    BIGINT,
    deleted       BOOLEAN      NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_users_roles   ON users USING GIN (roles);
CREATE INDEX IF NOT EXISTS idx_users_status  ON users (status);

CREATE TABLE IF NOT EXISTS supplier_profiles (
    id            BIGSERIAL PRIMARY KEY,
    user_id       BIGINT NOT NULL,
    company_name  VARCHAR(255) NOT NULL,
    country       VARCHAR(100) DEFAULT '',
    phone_numbers JSONB NOT NULL DEFAULT '[]'::jsonb,
    status        VARCHAR(20) NOT NULL DEFAULT 'active',
    created_at    TIMESTAMP NOT NULL DEFAULT now(),
    updated_at    TIMESTAMP NOT NULL DEFAULT now(),
    created_by    BIGINT,
    deleted       BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_supplier_profiles_user ON supplier_profiles (user_id);

-- ---------------------------------------------------------------------------
-- 2. Catalogue domain
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS brands (
    id         BIGSERIAL PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    slug       VARCHAR(100) NOT NULL UNIQUE,
    logo_url   VARCHAR(500),
    sort       INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    created_by BIGINT,
    deleted    BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS car_models (
    id         BIGSERIAL PRIMARY KEY,
    brand_id   BIGINT NOT NULL,
    name       VARCHAR(150) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    created_by BIGINT,
    deleted    BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_car_models_brand ON car_models (brand_id);

CREATE TABLE IF NOT EXISTS vehicles (
    id                BIGSERIAL PRIMARY KEY,
    supplier_id       BIGINT NOT NULL,
    make              VARCHAR(100) NOT NULL,
    model             VARCHAR(150) NOT NULL,
    year              INT NOT NULL,
    mileage           INT NOT NULL DEFAULT 0,
    vin               VARCHAR(50),
    fuel_type         VARCHAR(30),
    transmission      VARCHAR(30),
    engine_capacity   VARCHAR(50),
    color             VARCHAR(50),
    interior_color    VARCHAR(50),
    doors             INT,
    steering_side     VARCHAR(20),
    quantity          INT NOT NULL DEFAULT 1,
    dealer_price_aed  BIGINT,
    price_aed         BIGINT NOT NULL,
    currency          VARCHAR(10) NOT NULL DEFAULT 'AED',
    description_en    TEXT,
    description_ar    TEXT,
    description_full  JSONB NOT NULL DEFAULT '{}'::jsonb,
    images            JSONB NOT NULL DEFAULT '[]'::jsonb,
    status            VARCHAR(30) NOT NULL DEFAULT 'draft',
    is_featured       BOOLEAN NOT NULL DEFAULT FALSE,
    published_at      TIMESTAMP,
    version           INT NOT NULL DEFAULT 0,
    created_at        TIMESTAMP NOT NULL DEFAULT now(),
    updated_at        TIMESTAMP NOT NULL DEFAULT now(),
    created_by        BIGINT,
    deleted           BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_vehicles_catalogue ON vehicles (status, is_featured, created_at DESC);
CREATE INDEX IF NOT EXISTS idx_vehicles_make_model ON vehicles (make, model);
CREATE INDEX IF NOT EXISTS idx_vehicles_supplier ON vehicles (supplier_id);
CREATE INDEX IF NOT EXISTS idx_vehicles_price ON vehicles (price_aed);
CREATE INDEX IF NOT EXISTS idx_vehicles_trgm_make ON vehicles USING GIN (make gin_trgm_ops);

CREATE TABLE IF NOT EXISTS listing_approvals (
    id          BIGSERIAL PRIMARY KEY,
    vehicle_id  BIGINT NOT NULL,
    status      VARCHAR(20) NOT NULL DEFAULT 'pending',
    reason      TEXT,
    reviewed_by BIGINT,
    reviewed_at TIMESTAMP,
    created_at  TIMESTAMP NOT NULL DEFAULT now(),
    updated_at  TIMESTAMP NOT NULL DEFAULT now(),
    created_by  BIGINT,
    deleted     BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_listing_approvals_vehicle ON listing_approvals (vehicle_id, status);

CREATE TABLE IF NOT EXISTS favorites (
    id          BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    vehicle_id  BIGINT NOT NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT now(),
    updated_at  TIMESTAMP NOT NULL DEFAULT now(),
    deleted     BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT uq_favorites_customer_vehicle UNIQUE (customer_id, vehicle_id)
);
CREATE INDEX IF NOT EXISTS idx_favorites_customer ON favorites (customer_id);

-- ---------------------------------------------------------------------------
-- 3. Leads & trade domain
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS leads (
    id                BIGSERIAL PRIMARY KEY,
    subject           VARCHAR(30)  NOT NULL DEFAULT 'general',
    name              VARCHAR(100) NOT NULL,
    email             VARCHAR(255) NOT NULL,
    phone             VARCHAR(50),
    message           TEXT,
    source            VARCHAR(30)  NOT NULL DEFAULT 'form',
    vehicle_id        BIGINT,
    status            VARCHAR(30)  NOT NULL DEFAULT 'new',
    closer_id         BIGINT,
    closer_manager_id BIGINT,
    created_at        TIMESTAMP  NOT NULL DEFAULT now(),
    updated_at        TIMESTAMP  NOT NULL DEFAULT now(),
    created_by        BIGINT,
    deleted           BOOLEAN      NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_leads_status ON leads (status);
CREATE INDEX IF NOT EXISTS idx_leads_email  ON leads (email);
CREATE INDEX IF NOT EXISTS idx_leads_vehicle ON leads (vehicle_id);

CREATE TABLE IF NOT EXISTS deals (
    id                  BIGSERIAL PRIMARY KEY,
    deal_no             VARCHAR(40) NOT NULL UNIQUE,
    vehicle_id          BIGINT NOT NULL,
    customer_id         BIGINT NOT NULL,
    closer_id           BIGINT,
    lead_id             BIGINT,
    status              VARCHAR(40) NOT NULL DEFAULT 'pending_payment',
    destination_country VARCHAR(100),
    shipping_method     VARCHAR(50),
    price_aed           BIGINT NOT NULL DEFAULT 0,
    shipping_fee_aed    BIGINT NOT NULL DEFAULT 0,
    doc_fee_aed         BIGINT NOT NULL DEFAULT 0,
    inspection_fee_aed  BIGINT NOT NULL DEFAULT 0,
    deposit_amount_aed  BIGINT NOT NULL DEFAULT 0,
    balance_aed         BIGINT NOT NULL DEFAULT 0,
    currency            VARCHAR(10) NOT NULL DEFAULT 'AED',
    invoice_url         VARCHAR(500),
    version             INT NOT NULL DEFAULT 0,
    created_at          TIMESTAMP NOT NULL DEFAULT now(),
    updated_at          TIMESTAMP NOT NULL DEFAULT now(),
    created_by          BIGINT,
    deleted             BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_deals_customer ON deals (customer_id, status);
CREATE INDEX IF NOT EXISTS idx_deals_vehicle  ON deals (vehicle_id);

CREATE TABLE IF NOT EXISTS deal_events (
    id         BIGSERIAL PRIMARY KEY,
    deal_id    BIGINT NOT NULL,
    status     VARCHAR(40),
    note       TEXT,
    created_by BIGINT,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);
CREATE INDEX IF NOT EXISTS idx_deal_events_deal ON deal_events (deal_id, created_at);

CREATE TABLE IF NOT EXISTS payments (
    id                     BIGSERIAL PRIMARY KEY,
    deal_id                BIGINT,
    lead_id                BIGINT,
    customer_id            BIGINT NOT NULL,
    amount_cents           BIGINT NOT NULL,
    currency               VARCHAR(10) NOT NULL DEFAULT 'AED',
    payment_method         VARCHAR(20) NOT NULL DEFAULT 'manual',
    stripe_payment_intent_id VARCHAR(255),
    stripe_event_id        VARCHAR(255) UNIQUE,
    status                 VARCHAR(30) NOT NULL DEFAULT 'pending',
    approved_by            BIGINT,
    approved_at            TIMESTAMP,
    metadata               JSONB NOT NULL DEFAULT '{}'::jsonb,
    created_at             TIMESTAMP NOT NULL DEFAULT now(),
    updated_at             TIMESTAMP NOT NULL DEFAULT now(),
    deleted                BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_payments_customer ON payments (customer_id, status);
CREATE INDEX IF NOT EXISTS idx_payments_deal     ON payments (deal_id);

CREATE TABLE IF NOT EXISTS invoices (
    id         BIGSERIAL PRIMARY KEY,
    payment_id BIGINT NOT NULL,
    invoice_no VARCHAR(40) NOT NULL UNIQUE,
    file_url   VARCHAR(500),
    sent_at    TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted    BOOLEAN NOT NULL DEFAULT FALSE
);

-- ---------------------------------------------------------------------------
-- 4. Inspection / documents / logistics domain
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS inspection_requests (
    id           BIGSERIAL PRIMARY KEY,
    vehicle_id   BIGINT NOT NULL,
    customer_id  BIGINT NOT NULL,
    lead_id      BIGINT,
    inspector_id BIGINT,
    status       VARCHAR(30) NOT NULL DEFAULT 'pending_payment',
    amount_cents BIGINT NOT NULL DEFAULT 0,
    paid_at      TIMESTAMP,
    started_at   TIMESTAMP,
    completed_at TIMESTAMP,
    report_url   VARCHAR(500),
    created_at   TIMESTAMP NOT NULL DEFAULT now(),
    updated_at   TIMESTAMP NOT NULL DEFAULT now(),
    created_by   BIGINT,
    deleted      BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_inspection_requests_customer ON inspection_requests (customer_id, status);
CREATE INDEX IF NOT EXISTS idx_inspection_requests_vehicle  ON inspection_requests (vehicle_id);

CREATE TABLE IF NOT EXISTS inspection_items (
    id         BIGSERIAL PRIMARY KEY,
    request_id BIGINT NOT NULL,
    item_no    INT NOT NULL,
    group_code VARCHAR(10) NOT NULL,
    title      VARCHAR(200) NOT NULL,
    result     VARCHAR(10),
    note       TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted    BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_inspection_items_request ON inspection_items (request_id);

CREATE TABLE IF NOT EXISTS inspection_files (
    id         BIGSERIAL PRIMARY KEY,
    request_id BIGINT NOT NULL,
    group_code VARCHAR(10),
    object_key VARCHAR(500) NOT NULL,
    file_url   VARCHAR(500),
    taken_at   TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted    BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_inspection_files_request ON inspection_files (request_id);

CREATE TABLE IF NOT EXISTS customer_documents (
    id          BIGSERIAL PRIMARY KEY,
    deal_id     BIGINT NOT NULL,
    doc_type    VARCHAR(50) NOT NULL,
    file_url    VARCHAR(500),
    status      VARCHAR(30) NOT NULL DEFAULT 'requested',
    verified_by BIGINT,
    verified_at TIMESTAMP,
    created_at  TIMESTAMP NOT NULL DEFAULT now(),
    updated_at  TIMESTAMP NOT NULL DEFAULT now(),
    created_by  BIGINT,
    deleted     BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_customer_documents_deal ON customer_documents (deal_id, doc_type);

CREATE TABLE IF NOT EXISTS shipping_rates (
    id                 BIGSERIAL PRIMARY KEY,
    destination_country VARCHAR(100) NOT NULL,
    shipping_method    VARCHAR(50) NOT NULL,
    rate_aed           BIGINT NOT NULL DEFAULT 0,
    is_active          BOOLEAN NOT NULL DEFAULT TRUE,
    sort               INT NOT NULL DEFAULT 0,
    created_at         TIMESTAMP NOT NULL DEFAULT now(),
    updated_at         TIMESTAMP NOT NULL DEFAULT now(),
    deleted            BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS shipping_fixed_costs (
    id         BIGSERIAL PRIMARY KEY,
    name       VARCHAR(150) NOT NULL,
    amount_aed BIGINT NOT NULL DEFAULT 0,
    is_active  BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted    BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS delivery_steps (
    id          BIGSERIAL PRIMARY KEY,
    deal_id     BIGINT NOT NULL,
    step_key    VARCHAR(50) NOT NULL,
    completed   BOOLEAN NOT NULL DEFAULT FALSE,
    completed_at TIMESTAMP,
    note        TEXT,
    file_url    VARCHAR(500),
    created_at  TIMESTAMP NOT NULL DEFAULT now(),
    updated_at  TIMESTAMP NOT NULL DEFAULT now(),
    deleted     BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT uq_delivery_step UNIQUE (deal_id, step_key)
);

-- ---------------------------------------------------------------------------
-- 5. System domain
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS platform_settings (
    key        VARCHAR(100) PRIMARY KEY,
    value      JSONB NOT NULL DEFAULT '{}'::jsonb,
    updated_by BIGINT,
    updated_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS deposit_tiers (
    id            BIGSERIAL PRIMARY KEY,
    min_price_aed BIGINT NOT NULL DEFAULT 0,
    max_price_aed BIGINT,
    percentage    NUMERIC(6,3) NOT NULL DEFAULT 20,
    sort_order    INT NOT NULL DEFAULT 0,
    is_active     BOOLEAN NOT NULL DEFAULT TRUE,
    created_at    TIMESTAMP NOT NULL DEFAULT now(),
    updated_at    TIMESTAMP NOT NULL DEFAULT now(),
    deleted       BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS blog_topics (
    id         BIGSERIAL PRIMARY KEY,
    slug       VARCHAR(150) NOT NULL UNIQUE,
    name       VARCHAR(200) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted    BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS blog_articles (
    id           BIGSERIAL PRIMARY KEY,
    slug         VARCHAR(200) NOT NULL UNIQUE,
    title        VARCHAR(300) NOT NULL,
    content      TEXT,
    topic_id     BIGINT,
    cover_url    VARCHAR(500),
    published_at TIMESTAMP,
    seo_keywords VARCHAR(500),
    created_at   TIMESTAMP NOT NULL DEFAULT now(),
    updated_at   TIMESTAMP NOT NULL DEFAULT now(),
    created_by   BIGINT,
    deleted      BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS notifications (
    id         BIGSERIAL PRIMARY KEY,
    user_id    BIGINT NOT NULL,
    type       VARCHAR(50) NOT NULL,
    title      VARCHAR(300) NOT NULL,
    payload    JSONB NOT NULL DEFAULT '{}'::jsonb,
    read_at    TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted    BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE INDEX IF NOT EXISTS idx_notifications_user ON notifications (user_id, read_at);

CREATE TABLE IF NOT EXISTS operation_logs (
    id         BIGSERIAL PRIMARY KEY,
    user_id    BIGINT,
    module     VARCHAR(50),
    action     VARCHAR(100),
    target_id  BIGINT,
    detail     JSONB NOT NULL DEFAULT '{}'::jsonb,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);
CREATE INDEX IF NOT EXISTS idx_operation_logs_user ON operation_logs (user_id, created_at);

-- ============================================================================
-- Seed data (development/demo)
-- ============================================================================

-- Demo accounts. Password for all: password123  (bcrypt via pgcrypto)
INSERT INTO users (id, email, password_hash, first_name, last_name, country, phone, roles, status)
VALUES
    (1, 'admin@autoxpor.com',    crypt('password123', gen_salt('bf', 10)), 'Admin',    'AutoXpor', 'UAE', '+971500000001', '["admin"]'::jsonb,            'active'),
    (2, 'supplier@autoxpor.com', crypt('password123', gen_salt('bf', 10)), 'Dubai',    'Motors',   'UAE', '+971500000002', '["supplier"]'::jsonb,         'active'),
    (3, 'manager@autoxpor.com',  crypt('password123', gen_salt('bf', 10)), 'Supply',   'Manager',  'UAE', '+971500000003', '["supply_manager"]'::jsonb,   'active'),
    (4, 'customer@autoxpor.com', crypt('password123', gen_salt('bf', 10)), 'Happy',    'Customer', 'GB',  '+447500000004', '["customer"]'::jsonb,         'active'),
    (5, 'closer@autoxpor.com',   crypt('password123', gen_salt('bf', 10)), 'Sales',    'Closer',   'UAE', '+971500000005', '["closer"]'::jsonb,           'active'),
    (6, 'inspector@autoxpor.com',crypt('password123', gen_salt('bf', 10)), 'Inspect',  'Pro',      'UAE', '+971500000006', '["inspection"]'::jsonb,       'active'),
    (7, 'delivery@autoxpor.com', crypt('password123', gen_salt('bf', 10)), 'Logi',     'Agent',    'UAE', '+971500000007', '["delivery_agent"]'::jsonb,   'active'),
    (8, 'accountant@autoxpor.com',crypt('password123', gen_salt('bf', 10)),'Finance',  'Check',    'UAE', '+971500000008', '["accountant"]'::jsonb,       'active')
ON CONFLICT (id) DO NOTHING;

SELECT setval('users_id_seq', GREATEST((SELECT COALESCE(MAX(id), 1) FROM users), 1));

INSERT INTO supplier_profiles (user_id, company_name, country, phone_numbers, status)
SELECT 2, 'Dubai Motors Trading LLC', 'AE', '["+971500000002"]'::jsonb, 'active'
WHERE NOT EXISTS (SELECT 1 FROM supplier_profiles WHERE user_id = 2);

-- Brands & models
INSERT INTO brands (id, name, slug, sort) VALUES
    (1, 'Toyota',       'toyota',       1),
    (2, 'Nissan',       'nissan',       2),
    (3, 'BMW',          'bmw',          3),
    (4, 'Mercedes-Benz','mercedes-benz',4),
    (5, 'Land Rover',   'land-rover',   5),
    (6, 'Porsche',      'porsche',      6)
ON CONFLICT (id) DO NOTHING;

INSERT INTO car_models (brand_id, name) VALUES
    (1, 'Land Cruiser'), (1, 'Land Cruiser Prado'), (1, 'Camry'), (1, 'Corolla'), (1, 'Fortuner'),
    (2, 'Patrol'), (2, 'X-Trail'), (2, 'Sunny'), (2, 'Altima'),
    (3, 'X5'), (3, 'X3'), (3, '5 Series'), (3, '3 Series'),
    (4, 'G-Class'), (4, 'GLE'), (4, 'C-Class'), (4, 'E-Class'),
    (5, 'Range Rover'), (5, 'Range Rover Sport'), (5, 'Defender'),
    (6, 'Cayenne'), (6, 'Macan'), (6, '911');

-- Demo published vehicles (prices in AED cents; money = cents)
INSERT INTO vehicles
    (id, supplier_id, make, model, year, mileage, vin, fuel_type, transmission,
     engine_capacity, color, interior_color, doors, steering_side, quantity,
     dealer_price_aed, price_aed, currency, description_en, description_ar,
     images, status, is_featured, published_at)
VALUES
    (1, 2, 'Toyota', 'Land Cruiser', 2021, 45000, 'JTMHV05JXLA000101', 'petrol', 'automatic', 'V6 4.0L', 'White', 'Beige', 5, 'left', 1,
     16500000, 17900000, 'AED',
     'GCC-spec Land Cruiser V6, one owner, full service history, export documents ready.',
     'لاند كروزر فئة V6 مواصفات خليجية، مالك واحد، سجل صيانة كامل.',
     '["https://picsum.photos/seed/landcruiser1a/900/600","https://picsum.photos/seed/landcruiser1b/900/600","https://picsum.photos/seed/landcruiser1c/900/600"]'::jsonb,
     'published', TRUE, now() - interval '1 day'),
    (2, 2, 'Toyota', 'Land Cruiser Prado', 2020, 68000, 'JTMHU01J0L5000202', 'petrol', 'automatic', '2.7L 4-cyl', 'Black', 'Black', 5, 'left', 1,
     12900000, 13900000, 'AED',
     'Prado TX-L 4x4, GCC specs, clean title, accident free.',
     'برادو TX-L دفع رباعي، مواصفات خليجية، سجل نظيف.',
     '["https://picsum.photos/seed/prado2a/900/600","https://picsum.photos/seed/prado2b/900/600"]'::jsonb,
     'published', TRUE, now() - interval '2 days'),
    (3, 2, 'Nissan', 'Patrol', 2022, 21000, 'JN8AY2NF1N9500303', 'petrol', 'automatic', 'V8 5.6L', 'Pearl White', 'Camel', 5, 'left', 1,
     19800000, 21500000, 'AED',
     'Patrol Platinum V8, showroom condition, full option, GCC.',
     'باترول بلاتينيوم V8 بحالة ممتازة، مواصفات خليجية.',
     '["https://picsum.photos/seed/patrol3a/900/600","https://picsum.photos/seed/patrol3b/900/600"]'::jsonb,
     'published', TRUE, now() - interval '3 days'),
    (4, 2, 'BMW', 'X5', 2019, 82000, '5UXCR6C02KLL0404', 'petrol', 'automatic', '3.0L 6-cyl', 'Mineral Grey', 'Black', 5, 'left', 1,
     9700000, 10900000, 'AED',
     'BMW X5 xDrive40i, M Sport package, panoramic roof, GCC specs.',
     'بي إم دبليو X5 موديل xDrive40i حزمة M سبورت.',
     '["https://picsum.photos/seed/x5_4a/900/600","https://picsum.photos/seed/x5_4b/900/600"]'::jsonb,
     'published', TRUE, now() - interval '4 days'),
    (5, 2, 'Mercedes-Benz', 'G-Class', 2018, 96000, 'WDB4632361X050505', 'petrol', 'automatic', 'V8 4.0L', 'Black', 'Black', 5, 'left', 1,
     24800000, 26900000, 'AED',
     'G 500 AMG line, GCC specs, excellent mechanical condition.',
     'مرسيدس جي 500 فئة AMG مواصفات خليجية بحالة ممتازة.',
     '["https://picsum.photos/seed/gclass5a/900/600","https://picsum.photos/seed/gclass5b/900/600"]'::jsonb,
     'published', FALSE, now() - interval '5 days'),
    (6, 2, 'Land Rover', 'Range Rover', 2020, 54000, 'SALGA2KE2LA060606', 'petrol', 'automatic', '3.0L 6-cyl', 'Santorini Black', 'Ebony', 5, 'left', 1,
     18700000, 20500000, 'AED',
     'Range Rover Vogue, HSE trim, adaptive dynamics, GCC.',
     'رنج روفر فوج HSE ديناميكيات متكيفة.',
     '["https://picsum.photos/seed/rr6a/900/600","https://picsum.photos/seed/rr6b/900/600"]'::jsonb,
     'published', FALSE, now() - interval '6 days'),
    (7, 2, 'Porsche', 'Cayenne', 2021, 38000, 'WP1AA2AY3MDA070707', 'petrol', 'automatic', 'V6 3.0L', 'Jet Black', 'Black', 5, 'left', 1,
     18800000, 20600000, 'AED',
     'Cayenne base, comfort package, GCC, warranty until 2025.',
     'بورش كايين مع ضمان حتى 2025.',
     '["https://picsum.photos/seed/cayenne7a/900/600","https://picsum.photos/seed/cayenne7b/900/600"]'::jsonb,
     'published', FALSE, now() - interval '7 days'),
    (8, 2, 'Nissan', 'X-Trail', 2021, 31000, 'JN1TBAT32A080808', 'petrol', 'automatic', '2.5L 4-cyl', 'Gun Metallic', 'Black', 5, 'left', 1,
     7900000, 8900000, 'AED',
     'X-Trail 4WD, GCC, family car, one owner.',
     'نيسان إكس تريل دفع رباعي لمالك واحد.',
     '["https://picsum.photos/seed/xtrail8a/900/600","https://picsum.photos/seed/xtrail8b/900/600"]'::jsonb,
     'published', FALSE, now() - interval '8 days'),
    (9, 2, 'Toyota', 'Camry', 2022, 15000, '4T1G11AK1NU090909', 'petrol', 'automatic', '2.5L 4-cyl', 'Pearl White', 'Beige', 5, 'left', 1,
     8400000, 9400000, 'AED',
     'Camry SE, low mileage, GCC, showroom condition.',
     'كامري SE مسافة قليلة بحالة ممتازة.',
     '["https://picsum.photos/seed/camry9a/900/600","https://picsum.photos/seed/camry9b/900/600"]'::jsonb,
     'published', TRUE, now() - interval '9 days'),
    (10, 2, 'BMW', 'X3', 2020, 60000, 'WBATX1C50LJ101010', 'petrol', 'automatic', '2.0L 4-cyl', 'Black Sapphire', 'Black', 5, 'left', 1,
     10200000, 11400000, 'AED',
     'X3 xDrive30i, sport seats, GCC spec.',
     'بي إم دبليو X3 موديل xDrive30i.',
     '["https://picsum.photos/seed/x3_10a/900/600","https://picsum.photos/seed/x3_10b/900/600"]'::jsonb,
     'published', FALSE, now() - interval '10 days'),
    (11, 2, 'Land Rover', 'Defender', 2023, 12000, 'SALZ7BEX9PA111111', 'petrol', 'automatic', '3.0L 6-cyl', 'Gondwana Stone', 'Ebony', 5, 'left', 1,
     22800000, 24900000, 'AED',
     'Defender 110 SE, factory warranty, GCC.',
     'ديفندر 110 SE بضمان المصنع.',
     '["https://picsum.photos/seed/defender11a/900/600","https://picsum.photos/seed/defender11b/900/600"]'::jsonb,
     'published', FALSE, now() - interval '11 days'),
    (12, 2, 'Mercedes-Benz', 'GLE', 2020, 48000, '4JGFB4KB1LA121212', 'petrol', 'automatic', '3.0L 6-cyl', 'Obsidian Black', 'Black', 5, 'left', 1,
     15800000, 17300000, 'AED',
     'GLE 450 4MATIC, AMG line, GCC.',
     'مرسيدس GLE 450 4MATIC خط AMG.',
     '["https://picsum.photos/seed/gle12a/900/600","https://picsum.photos/seed/gle12b/900/600"]'::jsonb,
     'published', FALSE, now() - interval '12 days')
ON CONFLICT (id) DO NOTHING;

SELECT setval('vehicles_id_seq', GREATEST((SELECT COALESCE(MAX(id), 1) FROM vehicles), 1));

-- Deposit tier configuration (percentage of vehicle price for the deposit)
INSERT INTO deposit_tiers (min_price_aed, max_price_aed, percentage, sort_order, is_active) VALUES
    (0,       20000000,  20.000, 1, TRUE),
    (20000000, 50000000,  15.000, 2, TRUE),
    (50000000, 100000000, 10.000, 3, TRUE),
    (100000000, NULL,      5.000, 4, TRUE);

-- Platform settings (jsonb)
INSERT INTO platform_settings (key, value, updated_by) VALUES
    ('usd_rate',          '{"rate": 3.6725, "currency": "AED", "updatedAt": null}', 1),
    ('inspection_price',  '{"amountCents": 150000, "currency": "AED"}', 1),
    ('site',              '{"name": "AutoXpor", "whatsapp": "+971500000000", "supportEmail": "hello@autoxpor.example"}', 1)
ON CONFLICT (key) DO NOTHING;

-- Shipping rate examples
INSERT INTO shipping_rates (destination_country, shipping_method, rate_aed, is_active, sort) VALUES
    ('United Arab Emirates', 'local',        0,        TRUE, 0),
    ('Saudi Arabia',         'land',         450000,   TRUE, 1),
    ('Kuwait',               'land',         550000,   TRUE, 2),
    ('Qatar',                'land',         400000,   TRUE, 3),
    ('Oman',                 'land',         300000,   TRUE, 4),
    ('United Kingdom',       'roro',         7500000,  TRUE, 10),
    ('United States',        'roro',         11000000, TRUE, 11),
    ('Nigeria',              'roro',         9500000,  TRUE, 12),
    ('Australia',            'roro',         13000000, TRUE, 13);

INSERT INTO shipping_fixed_costs (name, amount_aed, is_active) VALUES
    ('Export documentation', 120000, TRUE),
    ('Port handling',         65000, TRUE),
    ('Insurance (per quote)', 150000, TRUE);
