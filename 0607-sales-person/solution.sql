# all person with no order for company red, company name not red
-- SELECT name
-- FROM SalesPerson
-- WHERE sales_id IN (
--     SELECT sales_id
-- FROM Orders
-- GROUP BY sales_id, com_id
-- HAVING com_id NOT IN (
--     SELECT com_id
--     FROM Company 
--     WHERE name = 'RED'
-- )
-- )

-- WITH red_sales AS (
--     SELECT sales_id
--     FROM Orders
--     WHERE com_id = (
--         SELECT com_id
--         FROM Company 
--         WHERE name = 'RED'
-- ))

-- SELECT name
-- FROM SalesPerson
-- WHERE sales_id NOT IN (
--     SELECT sales_id
--     FROM red_sales
-- )

-- SELECT name
-- FROM SalesPerson
-- WHERE sales_id NOT IN (
--     SELECT sales_id
--     FROM Orders INNER JOIN Company USING(com_id) 
--     WHERE name = "RED"
-- )

SELECT name
FROM SalesPerson s
WHERE NOT EXISTS (
    SELECT 1
    FROM Orders o INNER JOIN Company USING(com_id) 
    WHERE o.sales_id = s.sales_id AND name = "RED" 
)

