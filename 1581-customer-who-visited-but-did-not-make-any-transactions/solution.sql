# Write your MySQL query statement below
select customer_id,count(*) as count_no_trans
from Visits
where visit_id<>all (select visit_id as id
                        from  Transactions)
                        group by customer_id;
