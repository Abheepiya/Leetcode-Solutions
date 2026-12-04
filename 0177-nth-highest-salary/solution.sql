CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  RETURN (
      # nth highest distinct salary from the Employee table, return NULL if <n salary
      SELECT DISTINCT salary
      FROM (
        SELECT salary, DENSE_RANK() OVER(
            ORDER BY salary DESC
        ) as rnk
        FROM Employee
      ) AS d
     WHERE rnk=N
  );
END
