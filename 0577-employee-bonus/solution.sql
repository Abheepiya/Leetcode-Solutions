# Write your MySQL query statement below
#report the name and bonus amount, where bonous is <1000
#left join

SELECT E1.name, B1.bonus
FROM Employee E1
LEFT JOIN Bonus B1
ON E1.empId = B1.empId
WHERE B1.bonus<1000 OR B1.bonus IS null;
