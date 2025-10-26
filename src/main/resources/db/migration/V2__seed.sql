-- Seed data for riding school workshop

-- Instructors (10)
INSERT INTO instructors(full_name, specialization, created_at)
SELECT 'Instructor ' || x,
       CASE MOD(x,5)
           WHEN 0 THEN 'Dressage'
           WHEN 1 THEN 'Jumping'
           WHEN 2 THEN 'Eventing'
           WHEN 3 THEN 'Western'
           ELSE 'Beginner Basics'
       END,
       CURRENT_TIMESTAMP
FROM SYSTEM_RANGE(1, 10) AS t(x);

-- Riders (200)
INSERT INTO riders(full_name, level, credits, created_at)
SELECT 'Rider ' || x,
       CASE MOD(x,3)
           WHEN 0 THEN 'BEGINNER'
           WHEN 1 THEN 'INTERMEDIATE'
           ELSE 'ADVANCED'
       END,
       MOD(x*7, 50),
       CURRENT_TIMESTAMP
FROM SYSTEM_RANGE(1, 200) AS t(x);

-- Lessons (500) over the next 7 days
INSERT INTO lessons(title, start_time, duration_min, instructor_id, created_at)
SELECT 'Lesson #' || x,
       DATEADD('HOUR', MOD(x*3, 24), DATEADD('DAY', MOD(x,7), CURRENT_DATE)),
       CASE MOD(x,3) WHEN 0 THEN 45 WHEN 1 THEN 60 ELSE 90 END,
       MOD(x,10) + 1,
       CURRENT_TIMESTAMP
FROM SYSTEM_RANGE(1, 500) AS t(x);

-- Bookings (at least 2000)
INSERT INTO bookings(rider_id, lesson_id, status, created_at)
SELECT MOD(x,200) + 1,
       MOD(x*7,500) + 1,
       CASE MOD(x,3)
           WHEN 0 THEN 'NEW'
           WHEN 1 THEN 'CONFIRMED'
           ELSE 'CANCELED'
       END,
       DATEADD('MINUTE', -MOD(x, 1440), CURRENT_TIMESTAMP)
FROM SYSTEM_RANGE(1, 2200) AS t(x);

-- Credit accounts (1 per rider)
INSERT INTO credit_accounts(rider_id, balance, updated_at)
SELECT id, MOD(id*13, 301), CURRENT_TIMESTAMP
FROM riders;

-- Payments (200)
INSERT INTO payments(rider_id, amount, currency, status, created_at)
SELECT MOD(x,200) + 1,
       CAST(MOD(x*17, 5000) / 10.0 AS DECIMAL(10,2)),
       'RON',
       CASE MOD(x,4)
         WHEN 0 THEN 'INIT'
         WHEN 1 THEN 'AUTH'
         WHEN 2 THEN 'CAPTURED'
         ELSE 'FAILED'
       END,
       DATEADD('DAY', -MOD(x, 30), CURRENT_TIMESTAMP)
FROM SYSTEM_RANGE(1, 200) AS t(x);
