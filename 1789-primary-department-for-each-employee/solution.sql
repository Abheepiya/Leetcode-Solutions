# If the flag is 'N', the department is not the primary.
# Employees can belong to multiple departments. 

#  When the employee joins other departments, they need to decide which department is their primary department. Note that when an employee belongs to only one department, their primary column is 'N'.

# all the employees with their primary department (only one then that only put).

# group by employee id and dept find one with primary flag 'y' or is the count is 1 then that only

SELECT employee_id, department_id
FROM Employee
WHERE primary_flag = 'Y' OR employee_id IN (
    SELECT employee_id
    FROM Employee
    GROUP BY employee_id
    HAVING COUNT(*) = 1
);
