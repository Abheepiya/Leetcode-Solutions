# one col for next val one for thte prev val all odd will take val fromm next val if null itself, even will take prev val -> use lag and lead

-- Using window function
/*
SELECT id, 
CASE 
    WHEN id % 2 = 0 THEN LAG(student) OVER (ORDER BY id)  
    WHEN id % 2 = 1 AND id != (SELECT MAX(id) FROM Seat) THEN LEAD(student) OVER (ORDER BY id)            
    ELSE student
    END AS student
FROM Seat;
*/

SELECT
ROW_NUMBER() OVER(ORDER BY IF(MOD(id, 2) = 0, id - 1, id + 1)) AS id,
student
FROM Seat;

/*
SELECT 
CASE
    WHEN id % 2 = 0 THEN id - 1
    WHEN id % 2 = 1 AND id != (SELECT MAX(id) FROM Seat) THEN id + 1
    ELSE id
END AS id, student
FROM Seat
ORDER BY id;
*/
