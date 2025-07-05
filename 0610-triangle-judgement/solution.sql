# Sum of 2 sides must be greater than length of other side (holds for all pairs)
SELECT x,y,z, CASE WHEN (x+y>z AND x+z>y AND y+z>x) THEN 'Yes' ELSE 'No' END AS triangle
FROM Triangle 

