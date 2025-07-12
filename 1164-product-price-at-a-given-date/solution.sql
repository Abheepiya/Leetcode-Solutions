# price of all product in 2019-08-16 <= that date else 10
# max(date) such that it is <= 2019-08-16

# for each row find the max date less than or equal to that if it doesnt have one then 10
WITH Newest_prices AS (
    SELECT *, ROW_NUMBER() OVER(PARTITION BY product_id ORDER BY change_date DESC) AS latest_date
    FROM Products
    WHERE change_date <= '2019-08-16'
)

SELECT p.product_id, COALESCE(n.new_price,10) AS price
FROM (SELECT DISTINCT product_id FROM Products) p LEFT JOIN Newest_priceS n ON
p.product_id = n.product_id AND latest_date = 1
ORDER BY p.product_id;

/*
  CASE WHEN p2.new_price IS NULL THEN 10 ELSE p2.new_price END AS price
FROM (SELECT DISTINCT product_id FROM Products) AS p1 LEFT JOIN (
    SELECT product_id, MAX(change_date) AS fresh_date, new_price
    FROM Products
    WHERE change_date <= '2019-08-16'
    GROUP BY product_id
    -- HAVING MAX(change_date) <= '2019-08-16'
) AS p2 ON p1.product_id = p2.product_id 
*/
