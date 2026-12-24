# Write your MySQL query statement below
-- SELECT e.employee_id, COALESCE(t.salary, 0) AS bonus
-- FROM (
--     SELECT employee_id, salary
--     FROM Employees
--     WHERE employee_id % 2 != 0 AND name NOT LIKE("M%")
-- ) as t RIGHT JOIN Employees e ON t.employee_id = e.employee_id
-- ORDER BY employee_id

SELECT employee_id, 
CASE WHEN employee_id % 2 != 0 AND name NOT LIKE("M%") THEN salary ELSE 0 END AS bonus
FROM Employees
ORDER BY employee_id
