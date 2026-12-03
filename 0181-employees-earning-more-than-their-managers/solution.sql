# Write your MySQL query statement below
-- every one is employee, including manger --> self join/innerjoin

-- SELECT e1.name as Employee
-- FROM Employee e1 
-- WHERE e1.salary > (
--     SELECT e2.salary
--     FROM Employee e2
--     WHERE e1.managerId = e2.id
-- )

-- SELECT e1.name as Employee
-- FROM Employee e1 
-- WHERE EXISTS (
--     SELECT 1
--     FROM Employee e2
--     WHERE e1.managerId = e2.id AND e1.salary>e2.salary
-- )

SELECT e1.name as Employee
FROM Employee e1 
WHERE e1.id IN (
    SELECT e1.id
    FROM Employee e2
    WHERE e1.managerId = e2.id AND e1.salary>e2.salary
)
