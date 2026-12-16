# first buy then sell 
-- totalgain/loss

-- SELECT stock_name, SUM(CASE WHEN row_num%2 != 0 THEN -price ELSE price END) OVER (PARTITION BY stock_name) AS capital_gain_loss
-- SELECT stock_name, SUM(CASE WHEN row_num%2 != 0 THEN -price ELSE price END) AS capital_gain_loss
-- FROM (
--     SELECT stock_name, price, ROW_NUMBER() OVER(PARTITION BY stock_name) row_num
--     FROM Stocks
-- ) as t
-- GROUP BY stock_name

SELECT stock_name, SUM(CASE WHEN operation = 'Buy' THEN -price ELSE price END) AS capital_gain_loss
FROM Stocks
GROUP BY stock_name
