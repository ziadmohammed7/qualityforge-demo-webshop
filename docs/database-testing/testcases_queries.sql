USE opencartdb;

-- Customer registration validation
SELECT *
FROM oc_customer
WHERE email = 'qa.customer@example.com';

SELECT customer_id, email, date_added, status
FROM oc_customer
WHERE email = 'qa.registration@example.com';

SELECT customer_id, email, status
FROM oc_customer
WHERE email = 'qa.registration@example.com';

SELECT customer_id, email, status, date_added
FROM oc_customer
WHERE email = 'qa.registration@example.com';

-- Invalid email registration checks
SELECT *
FROM oc_customer
WHERE email = 'invalid-email-format';

-- Newsletter preference validation
SELECT
    customer_id,
    firstname,
    lastname,
    email,
    newsletter
FROM oc_customer
WHERE email = 'qa.newsletter@example.com';

-- Guest cart row validation
SELECT *
FROM oc_cart
WHERE customer_id = 0
ORDER BY cart_id DESC
LIMIT 1;

-- Validate a specific product was added to cart
SELECT COUNT(*)
FROM oc_cart
WHERE customer_id = 0
  AND product_id = 43;

-- Validate multiple cart rows for a guest session
SELECT *
FROM oc_cart
WHERE customer_id = 0
ORDER BY cart_id DESC
LIMIT 2;

-- Quantity update validation
SELECT quantity
FROM oc_cart
WHERE customer_id = 0
ORDER BY cart_id DESC
LIMIT 1;

-- Product-specific cart validation
SELECT *
FROM oc_cart
WHERE product_id = 47
ORDER BY cart_id DESC;

-- Recent cart audit
SELECT cart_id, customer_id, product_id, quantity, date_added
FROM oc_cart
ORDER BY cart_id DESC
LIMIT 5;

-- Cart line-total calculation validation
SELECT
    c.cart_id,
    c.customer_id,
    c.product_id,
    c.quantity,
    p.price,
    (p.price * c.quantity) AS line_total
FROM oc_cart c
JOIN oc_product p
    ON c.product_id = p.product_id
WHERE c.customer_id = 2
ORDER BY c.cart_id DESC;
