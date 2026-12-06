# Write your MySQL query statement below
# total number0oof players is group by and thwn count *
#  who logged in on the day immediately following their initial login,  next day login


/*
1. Find intial login
2. next day find 
3. if there such entry in sec table i.e is success_query
4. group by player_id for total player count
*/

-- SELECT
--     ROUND(
--         COUNT(DISTINCT A2.player_id) / COUNT(DISTINCT A1.player_id)
--     , 2) AS fraction
-- FROM
--     Activity A1
-- LEFT JOIN
--     Activity A2 ON A1.player_id = A2.player_id
--     AND DATEDIFF(A2.event_date, A1.event_date) = 1
-- WHERE
--     (A1.player_id, A1.event_date) IN (
--         SELECT player_id, MIN(event_date)
--         FROM Activity
--         GROUP BY player_id
--     );


-- SELECT ROUND(COUNT(*) / COUNT(player_id), 2.0) AS fraction  
-- SELECT ROUND(COUNT(DISTINCT player_id) / (SELECT COUNT(DISTINCT player_id) FROM Activity), 2.0) AS fraction  
-- FROM (
--     -- SELECT event_date as cur_date_login, MIN(event_date) OVER(partition by player_id order by event_date) min_date, LEAD(event_date) OVER(partition by player_id order by event_date) next_date_login, player_id
--     SELECT event_date as cur_date_login, MIN(event_date) OVER(partition by player_id) min_date, LEAD(event_date) OVER(partition by player_id order by event_date) next_date_login, player_id    
--     from Activity
-- ) as t
-- WHERE min_date = cur_date_login AND DATEDIFF(next_date_login, cur_date_login) = 1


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

/*
# Write your MySQL query statement below
select round(sum(A.event_date is not null)/count(*),2) as fraction from Activity as A
right join(
    select player_id, min(event_date) as m_date from Activity
    group by player_id
) as M
on(A.player_id = M.player_id and datediff(event_date, m_date) = 1)
*/




WITH first_login AS (
    SELECT event_date as cur_date_login, MIN(event_date) OVER(partition by player_id) min_date, LEAD(event_date) OVER(partition by player_id order by event_date) next_date_login, player_id    
    FROM Activity
)

SELECT ROUND(COUNT(DISTINCT player_id) / (SELECT COUNT(DISTINCT player_id) FROM Activity), 2.0) AS fraction  
FROM first_login
WHERE min_date = cur_date_login AND DATEDIFF(next_date_login, cur_date_login) = 1
