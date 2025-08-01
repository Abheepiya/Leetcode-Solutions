# prev 6 day + 1 -> where id == presntid - 7 remove this value from sum

-- using window function
SELECT DISTINCT visited_on,
SUM(amount) OVER(ORDER BY visited_on ASC RANGE BETWEEN INTERVAL 6 DAY PRECEDING AND CURRENT ROW) AS amount,
ROUND((SUM(amount) OVER(ORDER BY visited_on ASC RANGE BETWEEN INTERVAL 6 DAY PRECEDING AND CURRENT ROW))/7,2) AS average_amount 
FROM Customer
LIMIT 100000000000259 OFFSET 6;
