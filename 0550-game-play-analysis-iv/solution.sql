# Write your MySQL query statement below
# total number0oof players is group by and thwn count *
#  who logged in on the day immediately following their initial login,  next day login


/*
1. Find intial login
2. next day find 
3. if there such entry in sec table i.e is success_query
4. group by player_id for total player count
*/

SELECT
    ROUND(
        COUNT(DISTINCT A2.player_id) / COUNT(DISTINCT A1.player_id)
    , 2) AS fraction
FROM
    Activity A1
LEFT JOIN
    Activity A2 ON A1.player_id = A2.player_id
    AND DATEDIFF(A2.event_date, A1.event_date) = 1
WHERE
    (A1.player_id, A1.event_date) IN (
        SELECT player_id, MIN(event_date)
        FROM Activity
        GROUP BY player_id
    );


-- SELECT ROUND(success_query/COUNT(*),2) AS fraction  
-- FROM Activity
-- WHERE SUM(
--     CASE
--     WHEN 
--     (player_id,NEXT_DAY(event_date)) IN (
--     SELECT player_id,event_date
--     FROM Activity
--     GROUP BY player_id 
--     ) 
--     THEN 1 ELSE 0 END
--     ) AS success_query;
