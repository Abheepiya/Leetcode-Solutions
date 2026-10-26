# cancellation rate of requests with unbanned users
# dividing the number of canceled requests with unbanned users by the total number of requests with unbanned users on that day.
-- cancel/total
-- each day between "2013-10-01" and "2013-10-03"
-- two decimal rounding

-- !completed status: count(status!="complted")
-- group by day: count order per day divide it from !completed status in that group
-- but should be unbanned

-- filter it using unbanned

select t.request_at as Day, ROUND(
    SUM(CASE WHEN t.status!='completed' THEN 1 ELSE 0 END)/count(*),
    2.0) as 'Cancellation Rate'
from Trips t JOIN Users u1 ON t.client_id = u1.users_id 
    JOIN Users u2 ON t.driver_id = u2.users_id 
where u1.banned = "No" AND u2.banned = "No" 
    AND t.request_at BETWEEN "2013-10-01" AND "2013-10-03"
group by t.request_at
ORDER BY t.request_at

-- having request_at<="2013-10-03" and request_at>="2013-10-01"
