# average selling price for each product, diff in the perios, by checking sold table
# if not in sold table return 0
# Average selling price = Total Price of Product / Number of products sold.

-- ->NULLIF(X, 0) returns **NULL** if X = 0
-- -> SQL will return the first non-NULL value from left to right.
-- -> If all are NULL, then the result is NULL. here we add 0 at end so thts the first non NULL value

SELECT p.product_id, 
       COALESCE(ROUND(SUM(p.price * u.units) / SUM(u.units), 2), 0) AS average_price
FROM Prices p
LEFT JOIN UnitsSold u
ON p.product_id = u.product_id AND u.purchase_date BETWEEN p.start_date AND p.end_date
GROUP BY p.product_id;
