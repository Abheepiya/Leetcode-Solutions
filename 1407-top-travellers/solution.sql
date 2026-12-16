# Write your MySQL query statement below
SELECT name, CASE WHEN travelled_distance THEN travelled_distance ELSE 0 END AS travelled_distance
FROM (
    SELECT user_id, SUM(distance) AS travelled_distance
    FROM Rides
    GROUP BY user_id
) as rider_distance
RIGHT JOIN Users ON user_id = id
ORDER BY travelled_distance DESC, name ASC
