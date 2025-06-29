# Write your MySQL query statement below
# each product -> its first year sale

# group by product id, find min of all year in that group => product if first year, its quantity and the price also returned

# A product may have multiple sales entries in the same year. Note that the per-unit price.

SELECT s.product_id, s.year AS first_year, s.quantity, s.price
FROM Sales s
JOIN (
    SELECT product_id, MIN(year) AS first_year
    FROM Sales
    GROUP BY product_id
) AS t ON t.product_id =  s.product_id AND t.first_year = s.year;
-- WHERE (product_id, year) IN (
--     SELECT product_id, MIN(year) AS first_year
--     FROM Sales
--     GROUP BY product_id
-- );

