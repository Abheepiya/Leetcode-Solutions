# Write your MySQL query statement below
# Write a solution to find managers with at least five direct reports.
# manager ka id should be repeated in the coulum aleat 5 times

SELECT E.name
FROM Employee E
-- WHERE id IN (
--     SELECT emp.managerId
--     FROM Employee emp
--     WHERE emp.managerId IS NOT NULL
--     GROUP BY emp.managerId
--     HAVING Count(*)>=5
-- );
JOIN (
    SELECT managerId
    FROM Employee
    WHERE managerId IS NOT NULL
    GROUP BY managerId
    HAVING Count(*)>=5
) AS m ON E.id = m.managerId;
