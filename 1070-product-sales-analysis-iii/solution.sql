# Write your MySQL query statement below
# each product -> its first year sale

# group by product id, find min of all year in that group => product if first year, its quantity and the price also returned

# A product may have multiple sales entries in the same year. Note that the per-unit price.

SELECT product_id, year AS first_year, quantity, price
FROM Sales 
WHERE (product_id, year) IN (
    SELECT product_id, MIN(year) AS first_year
    FROM Sales
    GROUP BY product_id
);

