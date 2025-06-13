# fast
SELECT s.user_id,ROUND(AVG(CASE WHEN c.action = 'confirmed' THEN 1 ELSE 0 END),2) AS confirmation_rate
FROM Signups s LEFT JOIN Confirmations c ON s.user_id=c.user_id
GROUP BY s.user_id;

# slow
-- SELECT s.user_id,ROUND(
--     CASE 
--         WHEN COUNT(c.action) = 0 THEN 0.0
--         ELSE SUM(c.action = 'confirmed') / COUNT(c.action)
--     END
-- ,2) AS confirmation_rate
-- FROM Signups s LEFT JOIN Confirmations c ON s.user_id=c.user_id
-- GROUP BY s.user_id;

# wrong

-- SELECT joinedTable.user_id,ROUND(joinedTable.confirmed/joinedTable.total_sent,2) AS confirmation_rate
-- FROM (
--     SELECT s.user_id,COUNT(*) AS total_sent, SUM(c.action="confirmed") AS confirmed
--     FROM Signups s LEFT JOIN Confirmations c ON s.user_id=c.user_id
--     GROUP BY s.user_id
-- ) AS joinedTable;
