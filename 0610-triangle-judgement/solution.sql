# Sum of 2 sides must be greater than length of other side (holds for all pairs)

# You're deriving a new column (triangle) based on computations of existing columns, using cases hence it is complex

SELECT x,y,z, CASE WHEN (x+y>z AND x+z>y AND y+z>x) THEN 'Yes' ELSE 'No' END AS triangle
FROM Triangle;
