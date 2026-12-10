# Write your MySQL query statement below
-- group by customer number and count
SELECT customer_number
FROM Orders
GROUP BY customer_number
ORDER BY COUNT(*) DESC LIMIT 1
