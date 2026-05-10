/* =========================================================
   MSSQL SESSION MONITORING QUERIES
   Useful for identifying inactive sessions, active queries,
   and monitoring database connections.
   Works in SQL Server and can be executed from
   SQL Server Management Studio.
   ========================================================= */


/* =========================================================
   1. VIEW ALL USER SESSIONS
   Shows all active connections to the database
   ========================================================= */
SELECT 
    session_id,                -- Unique session ID
    login_name,                -- Database login
    host_name,                 -- Machine name
    program_name,              -- Application connecting to DB
    status,                    -- running / sleeping / suspended
    last_request_start_time,   -- When last query started
    last_request_end_time      -- When last query ended
FROM sys.dm_exec_sessions
WHERE is_user_process = 1;



/* =========================================================
   2. FIND INACTIVE (SLEEPING) SESSIONS
   Sleeping sessions are idle connections not executing queries
   ========================================================= */
SELECT 
    session_id,
    login_name,
    host_name,
    program_name,
    status,
    last_request_end_time
FROM sys.dm_exec_sessions
WHERE status = 'sleeping'
AND is_user_process = 1;



/* =========================================================
   3. FIND HOW LONG A SESSION HAS BEEN IDLE
   Calculates idle time in minutes
   ========================================================= */
SELECT 
    session_id,
    login_name,
    host_name,
    status,
    last_request_end_time,
    DATEDIFF(MINUTE, last_request_end_time, GETDATE()) AS idle_minutes
FROM sys.dm_exec_sessions
WHERE status = 'sleeping'
AND is_user_process = 1
ORDER BY idle_minutes DESC;



/* =========================================================
   4. VIEW CURRENTLY RUNNING QUERIES
   Shows queries currently executing in SQL Server
   ========================================================= */
SELECT 
    r.session_id,
    s.login_name,
    s.host_name,
    r.status,
    r.command,
    r.start_time,
    r.cpu_time,
    r.total_elapsed_time
FROM sys.dm_exec_requests r
JOIN sys.dm_exec_sessions s
ON r.session_id = s.session_id;



/* =========================================================
   5. COMPLETE SESSION + QUERY MONITORING
   Combines session info with running queries
   Useful for troubleshooting performance
   ========================================================= */
SELECT 
    s.session_id,
    s.login_name,
    s.host_name,
    s.program_name,
    s.status,
    r.command,
    r.cpu_time,
    r.total_elapsed_time
FROM sys.dm_exec_sessions s
LEFT JOIN sys.dm_exec_requests r
ON s.session_id = r.session_id
WHERE s.is_user_process = 1;



/* =========================================================
   6. KILL A SESSION (TERMINATE CONNECTION)
   Use carefully in production systems
   ========================================================= */

-- Example:
-- KILL 75;
