# prev 6 day + 1 -> where id == presntid - 7 remove this value from sum

/* 
using window function :
Thought process -
1. First 6 days should not be considered so we should remove it by making limit which will include all the rows but offset by 6
2. Single day might have multiple customers so we need to consider it as one row (i.e belongs to same date) when doing average so do / 7
3. The rows could be repetated as there is a chance of having multiple customers on same date so we need to consider interval rather than row count in "range" 6 preceding day from present day including the present day we need sum and avg
4. Single day might contain multiple customers so use distinct row wrt visited_on
*/


-- SELECT DISTINCT visited_on,
-- SUM(amount) OVER(ORDER BY visited_on ASC RANGE BETWEEN INTERVAL 6 DAY PRECEDING AND CURRENT ROW) AS amount,
-- ROUND((SUM(amount) OVER(ORDER BY visited_on ASC RANGE BETWEEN INTERVAL 6 DAY PRECEDING AND CURRENT ROW))/7,2) AS average_amount 
-- FROM Customer
-- LIMIT 100000000000259 OFFSET 6;

/*
Self join :
Thought process -
1. Join current day with the all other prev 6 days and sum it, avg it
2. Single day might contain multiple customers so use distinct row wrt visited_on so we need to consider single row with that visited date so we join with distinct list of visited date
3. We need to remove the first 6 so we can say when ever there are 6 rows associated with grouped row of visited date
*/

SELECT a.visited_on, SUM(amount) AS amount, ROUND((SUM(amount))/7,2) AS average_amount
FROM (SELECT DISTINCT visited_on FROM Customer) AS a JOIN Customer AS b ON
DATEDIFF(a.visited_on, b.visited_on) BETWEEN 0 AND 6
GROUP BY a.visited_on
HAVING COUNT(DISTINCT b.visited_on) = 7
ORDER BY a.visited_on;

