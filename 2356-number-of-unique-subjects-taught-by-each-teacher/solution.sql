# group by teacher_id, subject_id
-- SELECT teacher_id, COUNT(teacher_id) AS cnt
-- FROM (
--     SELECT teacher_id,subject_id
--     FROM Teacher
--     GROUP BY teacher_id,subject_id
-- ) AS res
-- GROUP BY teacher_id;
SELECT teacher_id, COUNT(DISTINCT subject_id) AS cnt
FROM Teacher
GROUP BY teacher_id;
