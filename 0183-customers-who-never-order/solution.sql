# Write your MySQL query statement below
-- ANTI JOIN: Give me customers who don't have orders
-- select c.name as Customers
-- from Customers c LEFT JOIN Orders o ON c.id = o.customerId
-- where o.id IS NULL

-- select c.name as Customers
-- FROM Customers c
-- WHERE c.id NOT IN (
--     select customerId FROM Orders
-- )

select c.name as Customers
FROM Customers c
WHERE NOT EXISTS (
    select 1 
    FROM Orders o 
    WHERE c.id = o.customerId
)
