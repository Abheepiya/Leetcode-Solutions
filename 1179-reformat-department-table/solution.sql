-- id, revenue colom for each month

-- SELECT DISTINCT id, revenue AS
-- CASE 
-- WHEN month = 'Jan' THEN "Jan_Revenue"
-- WHEN month = 'Feb' THEN "Feb_Revenue"
-- WHEN month = 'Mar' THEN "Mar_Revenue"
-- WHEN month = 'Apr' THEN "Apr_Revenue"
-- WHEN month = 'May' THEN "May_Revenue"
-- WHEN month = 'Jun' THEN "Jun_Revenue"
-- WHEN month = 'Jul' THEN "Jul_Revenue"
-- WHEN month = 'Aug' THEN "Aug_Revenue"
-- WHEN month = 'Sep' THEN "Sep_Revenue"
-- WHEN month = 'Oct' THEN "Oct_Revenue"
-- WHEN month = 'Nov' THEN "Nov_Revenue"
-- WHEN month = 'Dec' THEN "Dec_Revenue"
-- END
-- FROM Department e JOIN Department f ON e.id = f.id
-- SELECT id, revenue
-- FROM Department 
-- WHERE month = 'Jan' or month = 'Feb'

-- group by puts them into bucket, 
-- cannot access the col values bz there are multi row val in that group, 
-- it can be accessed via aggregate fxn which sends single value
-- to read rows inside a grouped bucket use CASE
-- aggregate function neglcts null

-- FROM -> GROUP BY (BUCKET) -> for each row CASE puts value for that new col -> MAX returns max val for that col

SELECT id, MAX(CASE WHEN month='Jan' THEN revenue ELSE NULL END) AS 'Jan_Revenue',
MAX(CASE WHEN month='Feb' THEN revenue ELSE NULL END) AS 'Feb_Revenue',
MAX(CASE WHEN month='Mar' THEN revenue ELSE NULL END) AS 'Mar_Revenue',
MAX(CASE WHEN month='Apr' THEN revenue ELSE NULL END) AS 'Apr_Revenue',
MAX(CASE WHEN month='May' THEN revenue ELSE NULL END) AS 'May_Revenue',
MAX(CASE WHEN month='Jun' THEN revenue ELSE NULL END) AS 'Jun_Revenue',
MAX(CASE WHEN month='Jul' THEN revenue ELSE NULL END) AS 'Jul_Revenue',
MAX(CASE WHEN month='Aug' THEN revenue ELSE NULL END) AS 'Aug_Revenue',
MAX(CASE WHEN month='Sep' THEN revenue ELSE NULL END) AS 'Sep_Revenue',
MAX(CASE WHEN month='Oct' THEN revenue ELSE NULL END) AS 'Oct_Revenue',
MAX(CASE WHEN month='Nov' THEN revenue ELSE NULL END) AS 'Nov_Revenue',
MAX(CASE WHEN month='Dec' THEN revenue ELSE NULL END) AS 'Dec_Revenue'
FROM Department
GROUP BY id

-- window
-- OVER (PARTITION BY id) looks at the entire partition window (id = 1) rather than just the single row it is currently sitting on.
-- Even when SQL is generating the output for Row 2 (id = 1, month = 'Feb', revenue = 7000), the expression MAX(CASE WHEN month = 'Jan' THEN revenue END) OVER (PARTITION BY id) tells SQL: "Step back, look at all rows in the id = 1 partition together, and find the max January revenue across that whole window."
-- CASE WHEN month = 'Jan' THEN revenue END (row-level): Evaluates each row inside the partition on its own (8000 on the Jan row, NULL on the Feb row, NULL on the Mar row).
-- MAX(...) OVER (PARTITION BY id) (partition-level): Takes all of those CASE results from every row in the id = 1 partition ([8000, NULL, NULL]), finds 8000, and puts 8000 on every row in that partition—even the Feb row.
