USE tradebeyond;

ALTER TABLE orders
    ADD COLUMN order_code VARCHAR(9);

UPDATE orders
SET order_code = CONCAT('ORD', LPAD(order_id, 6, '0'))
WHERE order_code IS NULL;

ALTER TABLE orders
    DROP PRIMARY KEY;

ALTER TABLE orders
    MODIFY COLUMN order_code VARCHAR(9) NOT NULL;

ALTER TABLE orders
    DROP COLUMN order_id;

ALTER TABLE orders
    CHANGE COLUMN order_code order_id VARCHAR(9) NOT NULL;

ALTER TABLE orders
    ADD PRIMARY KEY (order_id);
