-- The amount is odd or even uska sum

SELECT transaction_date, SUM(CASE WHEN amount%2!=0 THEN amount ELSE 0 END) AS odd_sum,
SUM(CASE WHEN amount%2=0 THEN amount ELSE 0 END) AS even_sum
FROM Transactions
GROUP BY transaction_date
ORDER BY transaction_date

-- SELECT transaction_date, SUM(amount) AS odd_sum
-- FROM Transactions
-- WHERE amount%2!=0
-- GROUP BY transaction_date

-- UNION ALL

-- SELECT transaction_date, SUM(amount) AS even_sum
-- FROM Transactions
-- WHERE amount%2=0
-- GROUP BY transaction_date

-- ORDER BY transaction_date
