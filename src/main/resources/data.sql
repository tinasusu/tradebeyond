USE tradebeyond;

INSERT IGNORE INTO users (UserID, username) VALUES
    (1, 'alice'),
    (2, 'bob');

INSERT IGNORE INTO product_category (category_id, category_name, tax_rate) VALUES
    (1, 'Electronics', 0.05),
    (2, 'Books', 0.00);

INSERT IGNORE INTO product (product_id, product_category_id, unit_price) VALUES
    (1, 1, 199.99),
    (2, 2, 29.99);

