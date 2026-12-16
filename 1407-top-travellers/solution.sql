# Write your MySQL query statement below
-- SELECT name, CASE WHEN travelled_distance THEN travelled_distance ELSE 0 END AS travelled_distance
-- FROM (
--     SELECT user_id, SUM(distance) AS travelled_distance
--     FROM Rides
--     GROUP BY user_id
-- ) as rider_distance
-- RIGHT JOIN Users ON user_id = id
-- ORDER BY travelled_distance DESC, name ASC

-- every single row in the u.id = 1 bucket has the exact same u.name (name is functionally dependent on the id so group by has only one value of name to that group)

SELECT u.name, COALESCE(SUM(r.distance),0) AS travelled_distance
FROM Users u LEFT JOIN Rides r ON u.id = r.user_id 
GROUP BY u.id
ORDER BY travelled_distance DESC, u.name ASC;
