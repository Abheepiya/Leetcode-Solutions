# first half of the year with second half
-- fuel eff = distkm/fuelconsumed for each travel
-- First half: January to June, Second half: July to December
-- second_half_avg - first_half_avg = efficiency improvement positive
-- 2 place deci

/*
1. find fuel effiency for each
2. group by driver id -- if it is bn jan and june then sum and the other half sum, then count how many it has in each quator
3. if count of both is greater than 0 then sum first half/count first half and for 2nd half too
4. if first < 2nd then do effiency
*/

/*
WITH fuel_efficiency_table AS
(
    SELECT *, distance_km/fuel_consumed AS fuel_eff
    FROM trips
),
grouped_efficiency AS(
    SELECT driver_id, 
    SUM(CASE WHEN MONTH(trip_date)>=1 AND MONTH(trip_date)<=6 THEN fuel_eff END) AS first_half_eff,
    SUM(CASE WHEN MONTH(trip_date)>=7 AND MONTH(trip_date)<=12 THEN fuel_eff END) AS second_half_eff,
    SUM(CASE WHEN MONTH(trip_date)>=1 AND MONTH(trip_date)<=6 THEN 1 END) AS first_half_trips,
    SUM(CASE WHEN MONTH(trip_date)>=7 AND MONTH(trip_date)<=12 THEN 1 END) AS second_half_trips
    FROM fuel_efficiency_table
    GROUP BY driver_id
),
valid_avg_efficiency AS (
    SELECT driver_id, 
    first_half_eff/first_half_trips AS first_half_avg,
    second_half_eff/second_half_trips AS second_half_avg
    FROM grouped_efficiency
    WHERE first_half_trips > 0 AND second_half_trips > 0 
)

SELECT v.driver_id, d.driver_name, 
ROUND(v.first_half_avg, 2) AS first_half_avg, 
ROUND(v.second_half_avg, 2) AS second_half_avg,
ROUND(v.second_half_avg - v.first_half_avg, 2) AS efficiency_improvement
FROM valid_avg_efficiency v JOIN drivers d ON v.driver_id = d.driver_id
WHERE v.first_half_avg < v.second_half_avg
ORDER BY efficiency_improvement DESC, d.driver_name ASC;
*/

WITH valid_avg_efficiency AS (
    SELECT driver_id, 
    AVG(CASE WHEN MONTH(trip_date) <= 6 THEN distance_km/fuel_consumed END) first_half_avg,
    AVG(CASE WHEN MONTH(trip_date) >= 7 THEN distance_km/fuel_consumed END) second_half_avg
    FROM trips
    GROUP BY driver_id
    HAVING first_half_avg < second_half_avg -- usually in SQL SELECT runs after HAVING, next do
    -- In SQL's three-valued logic (TRUE, FALSE, UNKNOWN), NULL < 14.02 (or NULL < NULL) does not return TRUE—it returns UNKNOWN. IF any avg is NULL i.e doesnt have any trips in that half
)

SELECT v.driver_id, d.driver_name, 
ROUND(v.first_half_avg, 2) AS first_half_avg, 
ROUND(v.second_half_avg, 2) AS second_half_avg,
ROUND(v.second_half_avg - v.first_half_avg, 2) AS efficiency_improvement
FROM valid_avg_efficiency v JOIN drivers d ON v.driver_id = d.driver_id
ORDER BY efficiency_improvement DESC, d.driver_name ASC;
