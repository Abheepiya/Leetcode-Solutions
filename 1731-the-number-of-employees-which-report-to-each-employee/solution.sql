# Write your MySQL query statement below
#employee d shuld be in the reports to and tht employee id,name,how many times it appears and avg of all reporting emp age per manager


# employee_id in the reports_to table and its count 

SELECT e.employee_id, e.name, t.reports_count, t.average_age
FROM Employees e JOIN(
    SELECT reports_to, COUNT(*) AS reports_count, ROUND(AVG(age)) AS average_age
    FROM Employees 
    GROUP BY reports_to
) AS t ON e.employee_id = t.reports_to
ORDER BY e.employee_id
