# Write your MySQL query statement below
-- at least one Positive test followed by at least one Negative
-- first positive test and the first negative test after that positive test
-- so only consider first pair

-- return postive and neg date for a patient 
-- if that is positive row return negative row

-- postive date > min(neg date) is the neg date
-- find all neg after this date

WITH recovered_table AS (
        SELECT c1.patient_id, DATEDIFF(MIN(c2.test_date), MIN(c1.test_date)) AS recovery_time
        FROM covid_tests c1 JOIN covid_tests c2 
        ON c1.patient_id = c2.patient_id
        WHERE c1.result = 'Positive' AND c2.result = 'Negative' AND c1.test_date<c2.test_date
        GROUP BY c1.patient_id
)

SELECT p.patient_id, p.patient_name, p.age, r.recovery_time
FROM patients p JOIN recovered_table r ON p.patient_id = r.patient_id
ORDER BY r.recovery_time ASC, p.patient_name ASC


-- GROUP BY c1.patient_id, c1.test_date, c2.test_date
-- HAVING c1.test_date < c2.test_date: CANT USE INSIDE GROUPING CONDITION
