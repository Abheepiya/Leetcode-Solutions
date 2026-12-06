# join such that one row has 3 consec ids, then check if their val are same

-- SELECT DISTINCT l1.num AS ConsecutiveNums
-- FROM Logs L1 
-- JOIN Logs L2 ON l1.id = l2.id - 1
-- JOIN Logs L3 ON l1.id = l3.id - 2
-- WHERE l1.num = l2.num AND l2.num = l3.num;

-- SELECT DISTINCT l1.num AS ConsecutiveNums
-- FROM Logs L1, Logs L2, Logs L3
-- WHERE (l1.id + 1 = l2.id AND l1.id + 2 = l3.id) AND (l1.num = l2.num AND l2.num = l3.num);

SELECT DISTINCT cur_num as ConsecutiveNums 
FROM (
    select id, num as cur_num, LAG(num,2) OVER(order by id) as prev_prev_num, LAG(num,1) OVER(order by id) as prev_num
    from Logs
) as t
WHERE prev_prev_num = prev_num AND prev_num = cur_num
