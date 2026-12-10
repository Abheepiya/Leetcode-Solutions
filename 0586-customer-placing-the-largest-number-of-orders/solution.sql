# Write your MySQL query statement below
-- group by customer number and count
-- SELECT customer_number
-- FROM Orders
-- GROUP BY customer_number
-- ORDER BY COUNT(*) DESC LIMIT 1


-- SELECT customer_number
-- FROM Orders
-- GROUP BY customer_number
-- HAVING COUNT(*) = (
--     SELECT MAX(order_count)
--     FROM (
--         SELECT COUNT(*) AS order_count
--         FROM Orders
--         GROUP BY customer_number
--     ) as t
-- )

WITH temp AS (
        SELECT COUNT(*) AS order_count, customer_number
        FROM Orders
        GROUP BY customer_number
)

SELECT customer_number
FROM (
    SELECT customer_number, RANK() OVER(ORDER BY order_count DESC) rnk
    FROM temp
) as f
WHERE rnk = 1

