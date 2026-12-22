# AGENTS.md — TasteMatch

## Working with this user
- User is learning Java/Spring; knows C/C++ and Flask/FastAPI. Take small steps, explain new concepts, and debug their code rather than rewriting it.
- User handwrites: auth/JWT, entity relationships, ownership checks, and the recommender. Explain and review these.
- Agent may generate: DTOs, repetitive CRUD, config, and most React UI.
- Ask the user to paste any file you need; never guess file contents.
- When the user says **"handoff"**, reply with the entire HANDOFF BLOCK below in one code block, with CURRENT STATE updated.

## Repo layout and gotchas
- Outer git repo is `D:\RecEng\RecEng`; the actual project is nested in `RecEng/`. Maven backend is `RecEng/backend`. Phase 0's first task is moving `RecEng` into its own repo.
- `backend/pom.xml` is Spring Boot `4.1.1` with Java `25`; the project plan's "Java 21" is stale. Local default JDK is 21, so `mvnw test` currently fails with `release version 25 not supported`. Use JDK 25 locally; the Dockerfile uses `eclipse-temurin-25` (and skips tests).
- Run commands from `RecEng/backend` (Windows): `.\mvnw.cmd test`, single test `.\mvnw.cmd test -Dtest=BackendApplicationTests`, run locally `.\mvnw.cmd spring-boot:run`.
- `MovieService.java` is at the package root but declares `package com.tastematch.backend.service`; move it to `src/main/java/com/tastematch/backend/service/`. Known typo: `HelloController` returns `"TasteMathc backend is working"`.
- Existing API: `/api/hello`, `/api/movies`, `/api/movies/{id}` (2 hardcoded movies, no DB). Actuator exposes only `health`; `server.port` uses `${PORT:8080}`. Dockerfile builds/runs the Spring Boot jar.
- Current files are minimal: no database, auth, TMDB, frontend, or recommender yet. `TasteMatch_Project_Plan.md` is the full plan but its "Current State" section is outdated.

## Architectural rules (do not drift)
- Hand-written HS256 JWT; never trust the token's `alg`. BCrypt passwords.
- Recommender in plain Java: weighted features + cosine similarity, with explainable reasons.
- One Docker image: Spring serves the React build. Secrets only in environment variables.

## HANDOFF BLOCK

```text
PROJECT: TasteMatch, a Letterboxd-style movie tracker with explainable content-based recommendations.

ME: Learning Java/Spring. I know C/C++ and Flask/FastAPI.

HOW TO HELP
- Small steps, explain new things, debug my code instead of rewriting it.
- I write auth/JWT, entity relationships, ownership checks and the recommender. You explain and review.
- You may generate DTOs, repetitive CRUD, config and most React UI.
- Ask me to paste any file you need. Don't guess its contents.
- When I say "handoff", reply with this whole block, with CURRENT STATE updated, in one code block.

STACK: Java 25, Spring Boot 4.1, Maven, Spring Security, JPA, Flyway, PostgreSQL, React + TypeScript (Vite), TMDB, Docker, Render + Neon.

DECISIONS: Hand-written HS256 JWT (never trust the token's alg), BCrypt passwords, recommender in plain Java (weighted features + cosine similarity), one Docker image with Spring serving React, secrets only in env vars.

PHASES (finish each "done" check before moving on)
0 Clean start: own repo, fix folders/typo, deploy. Done: tests pass, public /api/hello.
1 Database: User, Movie, WatchEntry, Flyway. Done: data survives restart.
2 Auth: register, login, JWT filter. Done: bad and expired tokens rejected.
3 TMDB: search, import, cache. Done: no duplicates, failures handled.
4 Tracking: log, ratings, reviews, watchlist. Done: users can't edit others' data.
5 Recommender: taste profile, ranking, reasons. Done: seen films excluded.
6 Frontend: all flows, TMDB attribution. Done: works without Postman.
7 Ship: Docker Compose, health check, README, demo. Done: fresh clone runs, live link works.

CURRENT STATE (22 Dec 2026)
Phase: 0, not started.
Works (from reading code, not run): /api/hello, /api/movies, /api/movies/{id} with 2 hardcoded movies, health check, Dockerfile.
Missing: database, auth, TMDB, frontend.
Known issues: MovieService.java folder doesn't match its package; "TasteMathc" typo; local JDK 21 cannot compile the Java 25 pom (tests not yet verified passing).
Next step: move RecEng into its own repo.
```
