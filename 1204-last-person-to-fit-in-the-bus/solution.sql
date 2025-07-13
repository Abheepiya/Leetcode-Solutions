# order by turn then one by one some it if sum goes above the target 100 return the lag person_name

WITH Ordered_table AS (
    SELECT *, SUM(weight) OVER(ORDER BY turn) AS s
    FROM Queue
),
Filtered AS (
    SELECT *
    FROM Ordered_table
    WHERE s<=1000
)

SELECT person_name 
FROM Filtered
ORDER BY s DESC
LIMIT 1;
