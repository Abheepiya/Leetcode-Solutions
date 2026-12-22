# Write your MySQL query statement below
-- between 2019-01-01 and 2019-03-31 inclusive.

-- SELECT DISTINCT s.product_id, p.product_name
-- FROM Sales s JOIN Product p ON s.product_id = p.product_id
-- WHERE s.sale_date >= '2019-01-01'
--   AND s.sale_date <= '2019-03-31' AND s.product_id NOT IN (
--     SELECT product_id
--     FROM Sales
--     WHERE sale_date < '2019-01-01' OR sale_date > '2019-03-31'
--   )

SELECT DISTINCT product_id, product_name
FROM Product
WHERE product_id IN (
    SELECT product_id
    FROM Sales
    GROUP BY product_id
    HAVING MIN(sale_date) >= '2019-01-01' AND MAX(sale_date) <= '2019-03-31'
)
