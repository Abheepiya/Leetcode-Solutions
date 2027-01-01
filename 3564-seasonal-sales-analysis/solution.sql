# Write your MySQL query statement below
-- pupular product category
-- sum by season max sum is popular, if tie then total revenue sum (quantity*price), if tie category asc
-- Winter: December, January, February
-- Spring: March, April, May
-- Summer: June, July, August
-- Fall: September, October, November


WITH seasoned_table AS (
    SELECT *, 
    CASE 
    WHEN MONTH(sale_date) IN (12, 1, 2) THEN 'Winter' 
    WHEN MONTH(sale_date) BETWEEN 3 AND 5 THEN 'Spring'
    WHEN MONTH(sale_date) BETWEEN 6 AND 8 THEN 'Summer'
    WHEN MONTH(sale_date) BETWEEN 9 AND 11 THEN 'Fall'
    END AS "season",
    quantity * price AS "revenue"
    FROM sales
),
sales_per_season_category AS (
    SELECT s.season, p.category, 
    SUM(s.quantity) AS total_quantity, 
    SUM(s.revenue) AS total_revenue,
    ROW_NUMBER() OVER(PARTITION BY s.season
    ORDER BY SUM(s.quantity) DESC, SUM(s.revenue) DESC, p.category ASC) AS rnk
    FROM seasoned_table s JOIN products p USING(product_id)
    GROUP BY s.season, p.category
)

SELECT season, category, total_quantity, total_revenue
FROM sales_per_season_category
WHERE rnk = 1
ORDER BY season;

-- WITH sale_cat_table AS (
--     SELECT *
--     FROM sales JOIN products USING(product_id)
-- )

-- SELECT category, SUM(quantity) 
-- -- SUM(CASE WHEN MONTH(sale_date) BETWEEN 12 AND 2 THEN quantity END) AS "winter_sales",
-- -- SUM(CASE WHEN MONTH(sale_date) BETWEEN 3 AND 5 THEN quantity END) AS "spring_sales",
-- -- SUM(CASE WHEN MONTH(sale_date) BETWEEN 6 AND 8 THEN quantity END) AS "summer_sales",
-- -- SUM(CASE WHEN MONTH(sale_date) BETWEEN 9 AND 11 THEN quantity END) AS "fall_sales",
-- -- SUM(CASE WHEN MONTH(sale_date) BETWEEN 12 AND 2 THEN quantity*price END) AS "winter_rev",
-- -- SUM(CASE WHEN MONTH(sale_date) BETWEEN 3 AND 5 THEN quantity*price END) AS "spring_rev",
-- -- SUM(CASE WHEN MONTH(sale_date) BETWEEN 6 AND 8 THEN quantity*price END) AS "summer_rev",
-- -- SUM(CASE WHEN MONTH(sale_date) BETWEEN 9 AND 11 THEN quantity*price END) AS "fall_rev"
-- FROM sale_cat_table
-- GROUP BY category

