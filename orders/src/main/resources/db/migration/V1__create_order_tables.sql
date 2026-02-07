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

-- ========================
-- ORDERS
-- ========================
CREATE TABLE orders (
                        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                        customer_id BIGINT,
                        status VARCHAR(50),
                        total_amount NUMERIC(19,2),
                        created_at TIMESTAMP WITH TIME ZONE
);

-- ========================
-- ORDER ITEMS
-- ========================
CREATE TABLE order_items (
                             id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                             order_id UUID NOT NULL,
                             product_id BIGINT,
                             product_name VARCHAR(255),
                             unit_price NUMERIC(19,2),
                             quantity INTEGER,
                             total_price NUMERIC(19,2),

                             CONSTRAINT fk_order_items_order
                                 FOREIGN KEY (order_id)
                                     REFERENCES orders(id)
                                     ON DELETE CASCADE
);

-- ========================
-- ORDER OUTBOX
-- ========================
CREATE TABLE order_outbox (
                              id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                              event_type VARCHAR(255),
                              aggregate_id UUID,
                              payload JSONB,
                              published BOOLEAN,
                              created_at TIMESTAMP WITH TIME ZONE,
                              published_at TIMESTAMP WITH TIME ZONE
);

-- ========================
-- INDEXES (Highly Recommended)
-- ========================
CREATE INDEX idx_order_items_order_id ON order_items(order_id);
CREATE INDEX idx_order_outbox_published ON order_outbox(published);
CREATE INDEX idx_orders_customer_id ON orders(customer_id);
