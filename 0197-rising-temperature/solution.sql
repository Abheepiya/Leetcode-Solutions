# Write your MySQL query statement below
SELECT W1.id as Id
FROM Weather W1
JOIN Weather W2 
ON DATEDIFF(W1.recordDate, W2.recordDate) = 1  -- Ensure it's yesterday
WHERE W1.temperature > W2.temperature;



-- where Weather.id!=1 and Weather.id>Weather.id-1;
