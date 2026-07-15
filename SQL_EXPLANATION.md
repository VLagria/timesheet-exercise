# SQL Optimization

## Bottlenecks

- Correlated subqueries in SELECT cause repeated lookups.
- The same subqueries are executed again during GROUP BY and ORDER BY.
- Missing index on time_from results in a full table scan.
- Missing indexes on employee_id and project_id slow JOIN operations.

## Improvements

- Replaced correlated subqueries with JOINs.
- Grouped and ordered using joined columns.
- Added indexes on filtering and joining columns.
- Suggested a covering index for larger datasets.