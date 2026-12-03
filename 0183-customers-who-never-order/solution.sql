# Write your MySQL query statement below
-- select c.name as Customers
-- from Customers c LEFT JOIN Orders o ON c.id = o.customerId
-- where o.id IS NULL

select c.name as Customers
FROM Customers c
WHERE c.id NOT IN (
    select customerId FROM Orders
)
