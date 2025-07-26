# starts with caps or lower letter and ends with @leetcode.com
# only contains _ . - in between

SELECT
    user_id,
    name,
    mail
FROM
    Users
WHERE
     REGEXP_LIKE(mail, '^[A-Za-z][A-Za-z0-9._-]*@leetcode\\.com$','c');
    -- RIGHT(mail,13) LIKE "@leetcode.com" AND LEFT(mail, LENGTH(mail)-13) RLIKE '^[A-Za-z][A-Za-z0-9._-]*$';

-- ^        => Start of string
-- $        => End of string
-- .        => Any one character
-- *        => 0 or more of previous
-- +        => 1 or more of previous
-- ?        => 0 or 1 of previous
-- []       => Any one inside (e.g. [a-zA-Z])
-- [^]      => NOT any inside
-- ()       => Grouping
-- |        => OR
-- \d       => Digit [0-9]
-- \w       => Word char [a-zA-Z0-9_]
-- \s       => Whitespace
-- {n}      => Exactly n times
-- {n,}     => At least n
-- {n,m}    => Between n and m
