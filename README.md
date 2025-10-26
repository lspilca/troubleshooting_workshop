# Riding School Workshop

Demo troubleshooting/debugging application for a riding school.

Technologies: Spring Boot 3.3, Java 25, JPA/Hibernate, H2 (in-memory), Flyway, Actuator, Validation.

## Run
- mvn spring-boot:run
- or ./mvnw spring-boot:run (on Unix) / mvnw.cmd spring-boot:run (Windows)

H2 console: http://localhost:8080/h2-console
Actuator health: http://localhost:8080/actuator/health


## Endpoints
- /ex1/price?lessons={n}&riderLevel={BEGINNER|INTERMEDIATE|ADVANCED}
- /ex2/lessons?includeBookings={true|false}&page=0&size=20
- /ex3/avatar/{riderId} (POST multipart file=... ; GET)
- /ex4/transfer?from=&to=&amount=
- /ex5/search?q=


## Exercises: 

You’ve been hired by Green Meadow Riding School to troubleshoot their new system. The owner, Clara, reported a handful of strange issues after going live. She isn’t technical, so she simply describes what she sees. It’s your job to reproduce, investigate, and fix what’s going on.

- "When I quote prices for new riders who only want a handful of lessons, the totals look a bit off. Sometimes there’s a small discount that shouldn’t be there, or the math feels inconsistent between quotes. Beginners notice it most, and they keep asking me to explain the numbers."

- "When my staff lists upcoming lessons, the pages don’t look stable. If we include booking details, we sometimes see duplicate lessons on one page and then missing ones on the next. Scrolling back and forth changes what we see, which confuses instructors."

- "Parents are trying to upload their kids’ rider photos (avatars). Some images upload fine, but others—especially bigger pictures—fail randomly or come back as broken when we try to view them later."

- "We use credit balances for families. Occasionally we transfer credit from one rider to another. Lately, transfers say they succeed, but later the numbers don’t add up. One family swears their balance went down and the other didn’t go up."

- "Search is moody. Sometimes it ignores obvious matches unless we type the name just right, and other times it takes too long to respond during busy hours. My staff ends up guessing instead of searching."

Notes for you:
- Treat Clara’s words as your starting point. Don’t assume where the problem is—observe, reproduce, measure, and only then change code.
- Keep changes minimal and focused. Add logging or tests as needed to gain confidence.
- The endpoints above are all you need to explore the system. The rest is up to your sleuthing.
