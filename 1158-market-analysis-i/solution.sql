# JOIN DATE of all users with order date has 2019
-- HAVING YEAR(order_date) = 2019

-- SELECT user_id AS buyer_id, join_date, CASE WHEN orders_in_2019 THEN orders_in_2019 ELSE 0 END AS orders_in_2019
-- SELECT user_id AS buyer_id, join_date, COALESCE(orders_in_2019,0) AS orders_in_2019
-- FROM (
--     SELECT buyer_id, COUNT(*) AS orders_in_2019
--     FROM Orders 
--     WHERE YEAR(order_date) = 2019
--     GROUP BY buyer_id
-- ) as Validorders RIGHT JOIN Users ON buyer_id = user_id

-- SELECT user_id AS buyer_id, join_date, COUNT(order_id) AS orders_in_2019
-- FROM Orders RIGHT JOIN Users ON buyer_id = user_id AND YEAR(order_date) = 2019
-- GROUP BY user_id

SELECT user_id AS buyer_id, join_date, SUM(
    IF(YEAR(order_date) = 2019, 1, 0) 
) AS orders_in_2019
FROM Orders RIGHT JOIN Users ON buyer_id = user_id
GROUP BY user_id
