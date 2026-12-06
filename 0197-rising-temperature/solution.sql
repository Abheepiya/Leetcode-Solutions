# Write your MySQL query statement below
-- SELECT W1.id as Id
-- FROM Weather W1
-- JOIN Weather W2 
-- ON DATEDIFF(W1.recordDate, W2.recordDate) = 1  -- Ensure it's yesterday
-- WHERE W1.temperature > W2.temperature;

-- have to get previous date's temp
SELECT id AS Id
FROM (
    select id, LAG(temperature) OVER(order by recordDate) as pre_temp, temperature as cur_temp, LAG(recordDate) OVER(order by recordDate) as pre_date, recordDate as cur_date
    from Weather
) AS t
WHERE DATEDIFF(cur_date, pre_date) = 1 AND pre_temp IS NOT NULL AND cur_temp>pre_temp




-- where Weather.id!=1 and Weather.id>Weather.id-1;
