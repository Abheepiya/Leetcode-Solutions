# group by number, if count == 1 and in max query
SELECT MAX(num) AS num
FROM(
    SELECT num
    FROM MyNumbers
    GROUP BY num
    HAVING COUNT(*) = 1) AS ans;
