# February 2020, product names that have at least 100 units
# find the product id which is in the feb 2020 and has least 100 units 

SELECT p.product_name, t.unit 
FROM Products p JOIN (
    SELECT product_id, SUM(unit) AS unit
    FROM Orders
    WHERE DATE_FORMAT(order_date,'%Y-%m') = '2020-02' 
    GROUP BY product_id
    HAVING SUM(unit)>=100
) AS t ON p.product_id = t.product_id;
