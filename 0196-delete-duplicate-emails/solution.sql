# Group by email -> min id utana
# Delete evry row which has id!= min id per group

/*
WITH UniqueIds AS (
    SELECT MIN(id) AS id, email
    FROM Person
    GROUP BY email
)
DELETE FROM Person WHERE id NOT IN (
   SELECT id FROM UniqueIds
);
*/

DELETE FROM Person WHERE id NOT IN (
   SELECT id FROM (
    SELECT MIN(id) AS id
    FROM Person
    GROUP BY email
   ) AS t
);
