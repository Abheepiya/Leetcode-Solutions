# Write your MySQL query statement below
-- SELECT d.name as Department, e.name as Employee, e.salary as Salary
-- FROM Employee e JOIN Department d ON e.departmentId = d.id
-- WHERE e.salary = (
--     SELECT MAX(e2.salary)
--     FROM Employee e2 
--     WHERE e.departmentId = e2.departmentId -- collect all the people of same dep to find max salary
-- )


-- GROUP BY e.departmentId : Returns the single row of grouped items cant access the original values: use window
-- HAVING e.salary = MAX(e.salary)

-- SELECT d.name as Department, e.name as Employee, e.salary as Salary
-- FROM (
--     SELECT salary, name, MAX(salary) OVER(PARTITION BY departmentId) AS max_salary, departmentId
--     FROM Employee 
-- ) AS e JOIN Department d ON e.departmentId = d.id
-- WHERE e.salary = e.max_salary

SELECT d.name as Department, e.name as Employee, e.salary as Salary
FROM (
    SELECT salary, name, DENSE_RANK() OVER(PARTITION BY departmentId ORDER BY salary DESC) AS rnk, departmentId
    FROM Employee 
) AS e JOIN Department d ON e.departmentId = d.id
WHERE rnk = 1
