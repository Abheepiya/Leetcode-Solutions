# atleast 5 >=5
SELECT class
FROM Courses
GROUP BY class
HAVING COUNT(*)>=5;
