# report the movies with an odd-numbered ID and a description that is not "boring".
# ordered by rating in descending order.

SELECT *
FROM Cinema 
WHERE Cinema.id%2 = 1 AND Cinema.description!='boring'
ORDER BY Cinema.rating DESC;
