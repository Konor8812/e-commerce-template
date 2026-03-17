-- ========================
-- PRODUCTS
-- ========================
CREATE TABLE products (
                          id BIGINT PRIMARY KEY,
                          name VARCHAR(255),
                          price NUMERIC(19,2)
);

-- todo: create indexes