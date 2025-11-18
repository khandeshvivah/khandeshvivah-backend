-- V1__init.sql : initial schema for KhandeshVivah

CREATE TABLE IF NOT EXISTS users (
  id BIGSERIAL PRIMARY KEY,
  phone VARCHAR(30) NOT NULL UNIQUE,
  role VARCHAR(30) NOT NULL DEFAULT 'USER',
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now()
);

CREATE TABLE IF NOT EXISTS profiles (
  id BIGSERIAL PRIMARY KEY,
  user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  name VARCHAR(200),
  gender VARCHAR(10),
  age INT,
  district VARCHAR(200),
  taluka VARCHAR(200),
  village VARCHAR(200),
  education VARCHAR(200),
  profession VARCHAR(200),
  primary_photo_url TEXT,
  status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
  biodata_locked BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now(),
  updated_at TIMESTAMP WITH TIME ZONE DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_profiles_district ON profiles (lower(district));

CREATE TABLE IF NOT EXISTS profile_photos (
  id BIGSERIAL PRIMARY KEY,
  profile_id BIGINT NOT NULL REFERENCES profiles(id) ON DELETE CASCADE,
  url TEXT NOT NULL,
  is_primary BOOLEAN NOT NULL DEFAULT FALSE,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now()
);

CREATE TABLE IF NOT EXISTS matches (
  id BIGSERIAL PRIMARY KEY,
  profile_from BIGINT NOT NULL REFERENCES profiles(id),
  profile_to BIGINT NOT NULL REFERENCES profiles(id),
  status VARCHAR(30) NOT NULL DEFAULT 'SHORTLISTED',
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now(),
  UNIQUE(profile_from, profile_to)
);

CREATE TABLE IF NOT EXISTS subscriptions (
  id BIGSERIAL PRIMARY KEY,
  user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  plan VARCHAR(100),
  started_at TIMESTAMP WITH TIME ZONE DEFAULT now(),
  ends_at TIMESTAMP WITH TIME ZONE,
  metadata JSONB
);

CREATE TABLE IF NOT EXISTS otps (
  id BIGSERIAL PRIMARY KEY,
  phone VARCHAR(30) NOT NULL,
  otp VARCHAR(10) NOT NULL,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now()
);

CREATE UNIQUE INDEX IF NOT EXISTS uq_users_phone ON users(phone);
