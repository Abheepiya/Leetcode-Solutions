# Write your MySQL query statement below
-- atleast 3 -> lag can be used and lead most recent to check that is order by review date
-- latest and earliest 

WITH three_rating_table AS (
    SELECT employee_id, review_date, rating, 
    LAG(rating, 1) OVER(PARTITION BY employee_id ORDER BY review_date) AS prev_rating,
    LEAD(rating, 1) OVER(PARTITION BY employee_id ORDER BY review_date) AS next_rating,
    DENSE_RANK() OVER(PARTITION BY employee_id ORDER BY review_date DESC) AS latest_rnk
    FROM performance_reviews
)

SELECT t.employee_id, e.name, next_rating - prev_rating AS improvement_score 
FROM three_rating_table t JOIN employees e ON t.employee_id = e.employee_id
WHERE latest_rnk = 2 AND prev_rating < rating AND rating < next_rating
ORDER BY improvement_score DESC, name ASC
