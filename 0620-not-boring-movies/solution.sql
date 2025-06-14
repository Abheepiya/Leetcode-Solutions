# report the movies with an odd-numbered ID and a description that is not "boring".
# ordered by rating in descending order.

SELECT *
FROM Cinema 
WHERE id % 2 = 1 AND description !='boring'
ORDER BY rating DESC;
