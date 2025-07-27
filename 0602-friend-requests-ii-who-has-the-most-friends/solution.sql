# group by accepter id + 1 for itself
# most count  return accepter id, count limit 1

-- SELECT accepter_id AS id, COUNT(*) + 1 AS num
-- FROM RequestAccepted
-- GROUP BY accepter_id
-- ORDER BY COUNT(*) + 1
-- LIMIT 1;

SELECT id, COUNT(*) AS num
FROM (
    SELECT requester_id AS id FROM RequestAccepted
    UNION ALL
    SELECT accepter_id AS id FROM RequestAccepted
) AS all_friends
GROUP BY id
ORDER BY num DESC
LIMIT 1;

