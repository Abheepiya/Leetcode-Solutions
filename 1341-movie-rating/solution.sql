# Find user who rated more movies if tie lexiographically smaller user name
# Find movies name with highest average rating in February 2020 if tie lexiographically smaller movie name

# return user name, movie name as results (Order by)

/*

# window function usage

# Movies -> where rank = 1
WITH RatedMovie AS(
    SELECT mr.movie_id, m.title, ROW_NUMBER() OVER (ORDER BY AVG(mr.rating) DESC, m.title ASC) AS rk
    FROM MovieRating mr JOIN Movies m ON mr.movie_id = m.movie_id
    # is in between 1 to 29
    WHERE mr.created_at>='2020-02-01' AND mr.created_at<='2020-02-29' 
    GROUP BY mr.movie_id, m.title
),
# User -> more number of movie -> rank 1
TopUser AS (
    SELECT mr.user_id, u.name, ROW_NUMBER() OVER (ORDER BY COUNT(mr.movie_id) DESC, u.name ASC) AS rk
    FROM MovieRating mr JOIN Users u ON mr.user_id = u.user_id 
    GROUP BY mr.user_id, u.name
)

SELECT name AS results FROM TopUser WHERE rk=1
UNION ALL
SELECT title AS results FROM RatedMovie WHERE rk=1; 

*/

# Think normally!
(
    SELECT u.name AS results
    FROM MovieRating mr JOIN Users u ON mr.user_id = u.user_id 
    GROUP BY u.name
    ORDER BY COUNT(mr.movie_id) DESC, u.name ASC
    LIMIT 1
) 
UNION ALL
(
    SELECT m.title AS results
    FROM MovieRating mr JOIN Movies m ON mr.movie_id = m.movie_id
    WHERE DATE_FORMAT(mr.created_at, '%Y-%m') = '2020-02'
    GROUP BY m.title
    ORDER BY AVG(mr.rating) DESC, m.title ASC
    LIMIT 1
);

-- SELECT name UNION title AS results
-- FROM RatedMovie m, TopUser u
-- WHERE m.rank = 1 OR u.rank = 1
