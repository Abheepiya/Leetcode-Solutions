# name is missing or salary is missing, join based on employee id then where they are null return
-- SELECT e.employee_id
-- FROM Employees e FULL OUTER JOIN Salaries s ON e.employee_id = s.employee_id
-- WHERE e.employee_id IS NULL OR s.employee_id IS NULL
-- -- WHERE e.name IS NULL OR s.salary IS NULL

-- NOT IN Return all the emloyee id from employees
-- SELECT employee_id
-- FROM Salaries s
-- WHERE NOT EXISTS(
--     SELECT 1
--     FROM Employees e
--     WHERE s.employee_id = e.employee_id
-- ) 

-- UNION ALL

-- SELECT employee_id
-- FROM Employees e
-- WHERE NOT EXISTS(
--     SELECT 1
--     FROM Salaries s
--     WHERE e.employee_id = s.employee_id
-- ) 
-- ORDER BY employee_id

SELECT employee_id
FROM Salaries 
WHERE employee_id NOT IN(
    SELECT employee_id
    FROM Employees 
) 

UNION ALL

SELECT employee_id
FROM Employees 
WHERE employee_id NOT IN(
    SELECT employee_id
    FROM Salaries 
) 
ORDER BY employee_id
