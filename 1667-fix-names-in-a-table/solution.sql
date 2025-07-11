# first make it lower case then capitalize
# RIGHT(name,LENGTH(name)-1)
SELECT user_id, CONCAT(UPPER(LEFT(name,1)), LOWER(SUBSTRING(name,2))) AS name
FROM Users
ORDER BY user_id;
