# Write a solution to find the percentage of immediate orders in the first orders of all customers, rounded to 2 decimal places.
# first order for each cstomer there is this order which was old(early)
# immediate order delivery date = order date

# first order is total in that fnd the count when the order is immediate
# for each customer do the find first order ->  from this find immediate order

SELECT ROUND(
    (SUM(CASE WHEN order_date = customer_pref_delivery_date THEN 1 ELSE 0 END)/COUNT(*)) * 100 ,2) AS immediate_percentage
FROM Delivery
# min date -> first order per customer
# if the customer and the order id combination is there -> in min order date per customer
WHERE (customer_id,order_date) IN (
    SELECT customer_id, MIN(order_date)
    FROM Delivery
    GROUP BY customer_id
);

/*
FROM (
    SELECT d1.delivery_id, d1.customer_id, COUNT(*) AS firstorder_count, d1.order_date,   d1.customer_pref_delivery_date
    FROM Delivery d1 JOIN Delivery d2 ON d1.delivery_id = d2. delivery_id
    WHERE d1.order_date <= d2.order_date
    GROUP BY d1.customer_id
)fs;*/
