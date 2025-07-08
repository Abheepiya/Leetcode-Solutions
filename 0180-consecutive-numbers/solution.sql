# join such that one row has 3 consec ids, then check if their val are same

SELECT DISTINCT l1.num AS ConsecutiveNums
FROM Logs L1 
JOIN Logs L2 ON l1.id = l2.id - 1
JOIN Logs L3 ON l1.id = l3.id - 2
WHERE l1.num = l2.num AND l2.num = l3.num;
