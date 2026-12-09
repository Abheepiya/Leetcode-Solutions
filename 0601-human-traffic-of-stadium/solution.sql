# 3 or more consecutive row_id should have value >= 100

WITH consec_people AS (
    SELECT id, visit_date, people, 
    LAG(people) OVER(ORDER BY id) AS prev_id_people,
    LAG(people, 2) OVER(ORDER BY id) AS before_prev_id_people,
    LEAD(people) OVER(ORDER BY id) AS next_id_people,
    LEAD(people, 2) OVER(ORDER BY id) AS after_next_id_people
    FROM Stadium
)

SELECT id, visit_date, people
FROM consec_people
WHERE (people>=100 and prev_id_people >= 100 and before_prev_id_people >= 100) OR
(prev_id_people >= 100 and people>=100 and next_id_people >= 100) OR
(people>=100 and next_id_people >= 100 and after_next_id_people >= 100)
ORDER BY visit_date ASC
