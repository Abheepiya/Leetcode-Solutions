-- rank based on date to get newest and oldest score or for each group put this date as sepearte col
# group by student id, subject having count >= 2 and in different date

-- IF(exam_date = first_date, score AS "first_score", score AS "latest_score") 

-- SELECT student_id, subject, 
-- MAX(CASE WHEN exam_date = first_date THEN score ELSE 0 END) AS "first_score", 
-- MAX(CASE WHEN exam_date = latest_date THEN score ELSE 0 END) AS "latest_score"
-- FROM (
--     SELECT student_id, subject, exam_date, score, MIN(exam_date) OVER(PARTITION BY student_id, subject) AS first_date, MAX(exam_date) OVER(PARTITION BY student_id, subject) AS latest_date
--     FROM Scores
-- ) as t
-- WHERE first_date!=latest_date 
-- GROUP BY student_id, subject
-- HAVING MAX(CASE WHEN exam_date = latest_date THEN score END) >
-- MAX(CASE WHEN exam_date = first_date THEN score END) 
-- ORDER BY student_id, subject;


-- can use dense rank with scores ranked, get high and lowest score from that wf with their column
-- group by id,subject if score is different obiously that is different date and if it is same then we dont have to worry since it will be removed in next case but same date can have
-- having latestscore>firstscore

WITH score_rnk_on_date AS (
    SELECT student_id, subject, exam_date, score, 
    DENSE_RANK() OVER(PARTITION BY student_id, subject ORDER BY exam_date ASC) AS first_score_rnk, 
    DENSE_RANK() OVER(PARTITION BY student_id, subject ORDER BY exam_date DESC) AS latest_score_rnk
    FROM Scores
), score_from_wf AS (
    SELECT student_id, subject,
    MAX(CASE WHEN first_score_rnk = 1 THEN score END) AS "first_score",
    MAX(CASE WHEN latest_score_rnk = 1 THEN score END) AS "latest_score", COUNT(exam_date) AS date_count
    FROM score_rnk_on_date
    GROUP BY student_id, subject
    -- HAVING COUNT(DISTINCT exam_date) > 1
)

SELECT student_id, subject, first_score, latest_score
FROM score_from_wf
WHERE latest_score>first_score AND date_count > 1;

-- SELECT student_id, subject, first_score, latest_score
-- FROM score_from_wf w
-- WHERE latest_score > first_score AND (
--     -- date is diff
--     SELECT exam_date
--     FROM Scores s
--     WHERE w.student_id = s.student_id AND w.subject = s.subject AND w.exam_date = s.exam_date AND w.first_score = s.score
-- ) != (
--     SELECT exam_date
--     FROM Scores s
--     WHERE w.student_id = s.student_id AND w.subject = s.subject AND w.exam_date = s.exam_date AND w.latest_score = s.score
-- )
