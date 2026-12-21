# de normalize

-- more rows than original table so use unionall

-- SELECT product_id, CASE 
-- WHEN store1 IS NOT NULL THEN "store1" AS store, store1 AS price END
-- WHEN store2 IS NOT NULL then "store2" AS store, store2 AS price END
-- WHEN store3 IS NOT NULL THEN "store3" AS store, store3 AS price END
-- FROM Products

SELECT product_id, "store1" AS "store", store1 AS price
FROM Products
WHERE store1 IS NOT NULL
UNION ALL
SELECT product_id, "store2" AS "store", store2 AS price
FROM Products
WHERE store2 IS NOT NULL
UNION ALL
SELECT product_id, "store3" AS "store", store3 AS price
FROM Products
WHERE store3 IS NOT NULL
