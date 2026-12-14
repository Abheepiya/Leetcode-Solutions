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

-- FROM -> OVER(WINDOW) -> row wise CASE works -> for all those row in the window MAX is applied -> so all rows in that window gets the MAX val for that col -> RANK is assigned to eliminate duplicate since now all rows are similar after processing all CASES in that WINDOW


-- WITH pivot_table AS (
--     SELECT id,
--         MAX(CASE WHEN month = 'Jan' THEN revenue END) OVER(PARTITION BY id) AS Jan_Revenue,
--         MAX(CASE WHEN month = 'Feb' THEN revenue END) OVER(PARTITION BY id) AS Feb_Revenue,
--         MAX(CASE WHEN month = 'Mar' THEN revenue END) OVER(PARTITION BY id) AS Mar_Revenue,
--         MAX(CASE WHEN month = 'Apr' THEN revenue END) OVER(PARTITION BY id) AS Apr_Revenue,
--         MAX(CASE WHEN month = 'May' THEN revenue END) OVER(PARTITION BY id) AS May_Revenue,
--         MAX(CASE WHEN month = 'Jun' THEN revenue END) OVER(PARTITION BY id) AS Jun_Revenue,
--         MAX(CASE WHEN month = 'Jul' THEN revenue END) OVER(PARTITION BY id) AS Jul_Revenue,
--         MAX(CASE WHEN month = 'Aug' THEN revenue END) OVER(PARTITION BY id) AS Aug_Revenue,
--         MAX(CASE WHEN month = 'Sep' THEN revenue END) OVER(PARTITION BY id) AS Sep_Revenue,
--         MAX(CASE WHEN month = 'Oct' THEN revenue END) OVER(PARTITION BY id) AS Oct_Revenue,
--         MAX(CASE WHEN month = 'Nov' THEN revenue END) OVER(PARTITION BY id) AS Nov_Revenue,
--         MAX(CASE WHEN month = 'Dec' THEN revenue END) OVER(PARTITION BY id) AS Dec_Revenue,
--         ROW_NUMBER() OVER(PARTITION BY id ORDER BY month) AS rnk
--     FROM Department
-- )

-- SELECT id, Jan_Revenue, Feb_Revenue, Mar_Revenue, Apr_Revenue, May_Revenue, Jun_Revenue, Jul_Revenue, Aug_Revenue, Sep_Revenue, Oct_Revenue, Nov_Revenue, Dec_Revenue
-- FROM pivot_table
-- WHERE rnk = 1;
