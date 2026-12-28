-- rank based on date to get newest and oldest score or for each group put this date as sepearte col
# group by student id, subject having count >= 2 and in different date

-- IF(exam_date = first_date, score AS "first_score", score AS "latest_score") 
SELECT student_id, subject, 
MAX(CASE WHEN exam_date = first_date THEN score ELSE 0 END) AS "first_score", 
MAX(CASE WHEN exam_date = latest_date THEN score ELSE 0 END) AS "latest_score"
FROM (
    SELECT student_id, subject, exam_date, score, MIN(exam_date) OVER(PARTITION BY student_id, subject) AS first_date, MAX(exam_date) OVER(PARTITION BY student_id, subject) AS latest_date
    FROM Scores
) as t
WHERE first_date!=latest_date 
GROUP BY student_id, subject
HAVING MAX(CASE WHEN exam_date = latest_date THEN score END) >
MAX(CASE WHEN exam_date = first_date THEN score END) 
ORDER BY student_id, subject;
