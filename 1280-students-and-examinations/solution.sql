# Write your MySQL query statement below
# three tables student subject examination
# student and examination are reffered, examination and subject is reffered
# times each student attended each exam
# both student name and subject name should be same

# give out the student name and all the subject name he attended
# then group by subject name and count it
# do this for all students

-- SELECT CountTable.student_id,S1.student_name,CountTable.subject_name,CountTable.attended_exams
-- FROM (
--     SELECT E1.student_id,E1.subject_name,count(*) as attended_exams
--     FROM Examinations E1
--     GROUP BY E1.subject_name,E1.student_id
-- ) AS CountTable RIGHT JOIN Students S1 ON S1.student_id = CountTable.student_id;


-- Cross join gives all possibilities
-- Left join adds actual exams only if they exist
-- Count happens only on matching ones, so no match = 0
-- Grouping is by student + subject, so it counts per pair

SELECT s.student_id, s.student_name, sub.subject_name, COUNT(e.subject_name) AS attended_exams
# map students to subjects (no matter if they give exam for it)
FROM Students s
CROSS JOIN Subjects sub
# each student attended how many exam (both student and subject should be there)
LEFT JOIN Examinations e
ON s.student_id = e.student_id AND sub.subject_name = e.subject_name
GROUP BY s.student_id,sub.subject_name,s.student_name
ORDER BY s.student_id,sub.subject_name;
