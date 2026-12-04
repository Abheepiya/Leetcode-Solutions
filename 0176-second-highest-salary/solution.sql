# Sort by the salary and return the rank 2
-- SELECT CASE WHEN salary IS NOT NULL THEN salary ELSE NULL END AS SecondHighestSalary
-- FROM (
--     SELECT ROW_NUMBER() OVER(ORDER BY salary) AS rk, salary
--     FROM Employee
-- ) AS t
-- WHERE rk = 2

-- SELECT (
--     SELECT DISTINCT salary
--     FROM Employee
--     ORDER BY salary DESC
--     LIMIT 1 OFFSET 1
-- ) AS SecondHighestSalary;

-- SELECT MAX(salary) AS SecondHighestSalary
-- FROM Employee
-- WHERE salary<(
--     SELECT MAX(salary)
--     FROM Employee
-- );

SELECT (
    SELECT salary
    FROM (
        SELECT DISTINCT salary, DENSE_RANK() OVER(
            ORDER BY salary DESC
        ) as rnk
        FROM Employee
    ) as t
    WHERE rnk = 2
) AS SecondHighestSalary
