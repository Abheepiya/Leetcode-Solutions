# Write your MySQL query statement below
-- // not unique
-- // 2 loops => inner query
-- // where 2 id's are not equal and is in inner query select that row

select distinct p1.email
from person as p1
where p1.email in (
    select p2.email
    from person as p2
    where p1.id<>p2.id
);
