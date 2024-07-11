# Write your MySQL query statement below
select unique_id ,name
from Employees e LEFT OUTER JOIN EmployeeUNI u on e.id=u.id;
#include all id even though the unique_id dosent exists NULL
