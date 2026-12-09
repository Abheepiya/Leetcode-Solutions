# 3 or more consecutive row_id should have value >= 100

-- WITH consec_people AS (
--     SELECT id, visit_date, people, 
--     LAG(people) OVER(ORDER BY id) AS prev_id_people,
--     LAG(people, 2) OVER(ORDER BY id) AS before_prev_id_people,
--     LEAD(people) OVER(ORDER BY id) AS next_id_people,
--     LEAD(people, 2) OVER(ORDER BY id) AS after_next_id_people
--     FROM Stadium
-- )

-- SELECT id, visit_date, people
-- FROM consec_people
-- WHERE (people>=100 and prev_id_people >= 100 and before_prev_id_people >= 100) OR
-- (prev_id_people >= 100 and people>=100 and next_id_people >= 100) OR
-- (people>=100 and next_id_people >= 100 and after_next_id_people >= 100)
-- ORDER BY visit_date ASC


-- 1. greater than 100
-- 2. atleat 3 consec: to find this we need to do something with id if it is consec all have same diff bn and we can group to make it count>3

WITH more_than_100_rank AS (
    SELECT id, visit_date, people, id - ROW_NUMBER() OVER(ORDER BY id) as grp
    FROM Stadium
    WHERE people>=100
), valid_grp AS (
    SELECT grp
    FROM more_than_100_rank
    GROUP BY grp
    HAVING COUNT(*)>=3
)

-- SELECT id, visit_date, people
-- FROM more_than_100_rank
-- WHERE grp IN (
--     SELECT grp
--     FROM more_than_100_rank
--     GROUP BY grp
--     HAVING COUNT(*)>=3
-- )

-- or can join
SELECT id, visit_date, people
FROM more_than_100_rank m JOIN valid_grp v ON m.grp = v.grp 
ORDER BY visit_date ASC
