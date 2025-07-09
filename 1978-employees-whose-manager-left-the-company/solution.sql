# salary is strictly less than $30000 & no manager 
# no manager = his employee_id is not there but marked still in manager_id

SELECT employee_id 
FROM Employees
WHERE salary<30000 AND manager_id NOT IN (
    SELECT employee_id FROM Employees
)
ORDER BY employee_id;
