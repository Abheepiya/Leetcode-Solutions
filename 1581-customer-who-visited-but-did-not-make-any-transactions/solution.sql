# Write your MySQL query statement below
-- select customer_id,count(*) as count_no_trans
-- from Visits
-- where visit_id<>all (select visit_id as id
--                         from  Transactions)
--                         group by customer_id;#just count(*) gives total number of such transaction not per customer

#left outer join
select customer_id,count(*) as count_no_trans
from Visits v left outer join Transactions t on v.visit_id=t.visit_id #condition for join
where t.transaction_id is null #condition for selectionn of rows
                        group by customer_id;
