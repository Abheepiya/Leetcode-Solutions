# Write your MySQL query statement below
# 27-7 28-6
# !end session 28-6 and 27-7

# group by date having them bn 28-6 to 27-7
# count the rows by grouping them by user id again and make sure activity type is not null

SELECT activity_date AS day, COUNT(DISTINCT user_id) AS active_users
FROM Activity
WHERE activity_type IS NOT NULL AND activity_date BETWEEN '2019-06-28' AND '2019-07-27'
GROUP BY activity_date;
-- HAVING activity_date BETWEEN '2019-06-28' AND '2019-07-27';
