# Write your MySQL query statement below
#employee d shuld be in the reports to and tht employee id,name,how many times it appears and avg of all reporting emp age per manager


# employee_id in the reports_to table and its count 

SELECT e.employee_id, e.name, t.reports_count, t.average_age
FROM Employees e JOIN(
    SELECT reports_to, COUNT(*) AS reports_count, ROUND(AVG(age)) AS average_age
    FROM Employees 
    GROUP BY reports_to
) AS t ON e.employee_id = t.reports_to
ORDER BY e.employee_id;

/*
SELECT
  e1.employee_id,
  e1.name,
  COUNT(e2.reports_to) AS reports_count,
  ROUND(AVG(e2.age)) AS average_age
FROM Employees e1
JOIN Employees e2 ON e1.employee_id = e2.reports_to
GROUP BY e1.employee_id, e1.name
ORDER BY e1.employee_id;
*/
