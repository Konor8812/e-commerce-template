-- Enable UUID generation (Postgres)
CREATE EXTENSION IF NOT EXISTS "pgcrypto";


-- ========================
-- USERS
-- ========================
CREATE TABLE users (
                       id BIGINT PRIMARY KEY,
                       name VARCHAR(255),
                       email VARCHAR(255)
);

-- ========================
-- PRODUCTS
-- ========================
CREATE TABLE products (
                          id BIGINT PRIMARY KEY,
                          name VARCHAR(255),
                          price NUMERIC(19,2)
);

-- todo: create indexes