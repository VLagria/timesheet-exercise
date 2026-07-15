-- Optimized Weekly Hours Report

SELECT
    t.employee_id,
    e.name AS employee_name,
    p.name AS project_name,
    SUM(EXTRACT(EPOCH FROM (t.time_to - t.time_from)) / 3600) AS total_hours
FROM time_record t
         JOIN employee e
              ON e.id = t.employee_id
         JOIN project p
              ON p.id = t.project_id
WHERE t.time_from >= NOW() - INTERVAL '1 week'
GROUP BY
    t.employee_id,
    e.name,
    p.name
ORDER BY
    e.name,
    p.name;

-- Recommended Indexes For Optimization

CREATE INDEX idx_time_record_time_from
    ON time_record(time_from);

CREATE INDEX idx_time_record_employee
    ON time_record(employee_id);

CREATE INDEX idx_time_record_project
    ON time_record(project_id);

-- Optional covering index

CREATE INDEX idx_time_record_covering
    ON time_record(time_from, employee_id, project_id);