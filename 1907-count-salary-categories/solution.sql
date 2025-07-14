-- Create the reference category table
/*
WITH Cat_ori AS (
  SELECT 'Low Salary' AS category
  UNION 
  SELECT 'Average Salary'
  UNION
  SELECT 'High Salary'
),
Cat_table AS (
  SELECT 
    CASE 
      WHEN income < 20000 THEN 'Low Salary'
      WHEN income >= 20000 AND income <= 50000 THEN 'Average Salary'
      ELSE 'High Salary'
    END AS cate
  FROM Accounts
)
*/

SELECT 
  c1.category, 
  COUNT(c2.cate) AS accounts_count
FROM (
  SELECT 'Low Salary' AS category
  UNION ALL
  SELECT 'Average Salary'
  UNION ALL
  SELECT 'High Salary'
) AS c1
LEFT JOIN (
    SELECT 
    CASE 
      WHEN income < 20000 THEN 'Low Salary'
      WHEN income >= 20000 AND income <= 50000 THEN 'Average Salary'
      ELSE 'High Salary'
    END AS cate
  FROM Accounts
) AS c2 
ON 
  c1.category = c2.cate
GROUP BY 
  c1.category
ORDER BY 
  c1.category;
