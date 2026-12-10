SELECT
    query_name,
    ROUND(AVG(rating / position), 2) AS quality,
    ROUND(sum(rating<3)/count(*)*100,2) as poor_query_percentage
FROM Queries
GROUP BY query_name;