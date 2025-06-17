# percentage of the users registered in each contest rounded to two decimals.
# per contest how many users??
# percentage = (users in contest/ total users in the universe) * 100

# group by contest name and count it => users in contest
SELECT r.contest_id,  ROUND((COUNT(r.contest_id)/(SELECT COUNT(*) FROM Users))*100,2) AS percentage 
FROM Register r
GROUP BY r.contest_id
ORDER BY percentage DESC, r.contest_id ASC;
