# top 3 salaries in each dept use rank to give ranking based on salary
# then select 3 ranks rows of each dept 
# if onl one or 2 also it should work

# dept, employee name, salary
SELECT dept AS Department, emp AS Employee, sal AS Salary
FROM (
    SELECT d.name AS dept, e.name AS emp, e.salary AS sal,
    DENSE_RANK() OVER(PARTITION BY d.name ORDER BY salary DESC) AS rnk
    FROM Employee e 
    JOIN Department d ON e.departmentId = d.id
    -- GROUP BY d.name
) AS t
WHERE rnk<=3;
