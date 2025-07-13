# order by turn then one by one some it if sum goes above the target 100 return the lag person_name


SELECT person_name 
FROM (
    SELECT *, SUM(weight) OVER(ORDER BY turn) AS s
    FROM Queue
) AS t
WHERE s<=1000
ORDER BY s DESC
LIMIT 1;
