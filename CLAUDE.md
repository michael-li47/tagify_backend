# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Current plan — read this first

Active work follows a phased revival plan kept outside this repo:
https://claude.ai/artifact/FYzRvFZM3Ews6TcS7umZCY

Two things from it govern almost any change here:

1. **Auth moved to the frontend.** The decision is Authorization Code + PKCE handled
   entirely in the React app. This backend does **not** implement OAuth, does not hold
   a client secret, and does not exchange codes for tokens. When it is eventually
   needed, it acts as a *resource server*: it reads the frontend's
   `Authorization: Bearer <spotify_token>`, calls Spotify `GET /v1/me` to resolve the
   user, and upserts a local `app_user` row.
2. **This backend is not needed yet.** The near-term goal is a frontend-only walking
   skeleton. Backend work begins only once tags must persist.

## Commands

No standalone `mvn` is installed; use the wrapper.

- `./mvnw spring-boot:run` — run the app (port 8080)
- `./mvnw clean verify` — full build and test
- `./mvnw test` — tests only
- `./mvnw test -Dtest=ClassName#methodName` — a single test

Requires a running PostgreSQL. The datasource points at `localhost:5432/test`.

## Architecture

Spring Boot 3.4.2 on Java 23, Postgres via JPA, Lombok. Roughly a dozen small classes;
there is very little real logic here yet.

`BackendApplication` is the entry point. `SecurityConfig` sets CORS (origin
`http://localhost:3000`, GET/POST), disables CSRF, is stateless, and currently
permits every request. `TestController` holds demo endpoints. `User`/`UserRepo` are
placeholder persistence. There is **no tag domain of any kind** — no Tag, Track, or
Playlist entity, and no endpoint that reads or writes one.

## Known issues to be aware of

- `SpotifyController.getToken` is annotated `@GetMapping(consumes = "/auth/getToken")`.
  The path was put in `consumes`, which declares content types, so Spring never maps
  this endpoint. The body returns a `"Yippee"` stub regardless. Slated for deletion,
  not repair — auth belongs to the frontend now.
- `SpotifyService.requestSpotifyAuthorization()` is never called and is fundamentally
  wrong: it issues a server-side GET against Spotify's `/authorize`, which is a browser
  redirect endpoint, with a malformed JSON-in-querystring. Also slated for deletion.
- `configs/CorsConfig.java` registers a *second* CORS source allowing all origins,
  methods, and headers, conflicting with `SecurityConfig`. Delete it; keep
  `SecurityConfig`'s.
- `spring.datasource.password` in `application.properties` is a non-defaulted
  `${SPRING_DATASOURCE_PASSWORD}` placeholder, so the password comes from that
  environment variable and a missing value fails fast at startup with a message naming
  the variable. It is currently set at **User** scope on this machine, not Machine
  scope, so a shell or IDE that was already running when it was set will not see it and
  needs restarting. The old password is still in git history (commit `e92f76e`,
  "initial", an ancestor of `main`) and this repo is public; that was accepted
  deliberately — the credential was **rotated**, which is the fix, rather than
  rewriting history. This is not an open problem. A stale
  `target/classes/application.properties` can still hold the old, now-rejected
  password; `./mvnw clean` clears it. A `java -jar` run or an IDE config that skips
  resource copying can otherwise fail auth with a misleading error.
- `pom.xml` pins `spring-boot-starter-security` to **3.3.4** against a **3.4.2** parent,
  overriding the managed version. It also carries both `gson` and Jackson, a legacy
  `javax.json-api`, a redundant `provided` `jakarta.servlet-api`, and an unused
  `spring-boot-starter-data-rest`.
- `User` is a placeholder: `@Table(name = "table_1")` with only `id` and `name`, exposed
  by no endpoint.
- `BackendApplicationTests` contains only an empty `contextLoads()`.
