# ratio between query rating and its position. : quality
# The percentage of all queries with rating less than 3. -> <3/all query *100 : poor query percentage
SELECT query_name, ROUND(AVG(rating * 1.0 / position), 2) AS quality,
    ROUND((SUM(CASE WHEN rating < 3 THEN 1 ELSE 0 END) / COUNT(*)) * 100, 2) AS poor_query_percentage
FROM Queries 
GROUP BY query_name;
