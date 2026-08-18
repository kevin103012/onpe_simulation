# AGENTS.md

Two-package repo: `backend/` (Spring Boot 3.5.7, Java 21) + `frontend/` (React 19 + Vite + pnpm). No root workspace tooling; run each package from its own directory.

## Frontend (`frontend/`)

- Package manager is **pnpm** (prefer `pnpm` over `npm` despite the stray `package-lock.json`).
- Commands: `pnpm dev`, `pnpm build` (= `tsc -b && vite build`), `pnpm lint` (`eslint .`). No test framework is installed.
- Path alias `@` → `./src` is configured in `vite.config.ts` AND `tsconfig.app.json` (`paths`); `tsconfig.node.json` only covers `vite.config.ts` and does not need it.
- UI stack: MUI v7 core (`@mui/material`) with `@mui/x-charts` v8, Tailwind, `sweetalert2`, `lucide-react`, `react-router-dom` v7. Follow whichever the file already uses (MUI + Tailwind are both used).
- API URL comes from `VITE_API_BASE_URL` (defaults to `http://localhost:8080/api/v1`). Auth is passed as a raw `Authorization` header token, not a Bearer scheme.
- Gotcha: the base URL is applied inconsistently — `src/hooks/useAuth.ts` and `src/hooks/useElections.ts` hardcode `http://localhost:8080/api/v1/...`, while `src/services/*` read `import.meta.env.VITE_API_BASE_URL`. Match the file you're editing; don't assume the env var is honored everywhere.
- Deploys to Vercel as a SPA: `vercel.json` rewrites all routes to `index.html`. Keep `build.outDir = 'dist'`.

## Backend (`backend/`)

- Entrypoint: `backend/src/main/java/.../VotoSafeApplication.java`. Package root is `com.voto_safe.voto_safe.backend` (note nested `backend`).
- **Windows**: use `mvnw.cmd` (plain `./mvnw` is the Unix launcher). Java 21 required.
- Runs on port `8080`. Chat feature requires local **Ollama** at `localhost:11434` with model `llama3` (Spring AI); `config/OpenAiConfig.java` is an empty stub.
- DB is a remote Supabase PostgreSQL; credentials and DB URL live directly in `backend/src/main/resources/application.properties` (committed). Do not commit new secrets.
- `spring.jpa.hibernate.ddl-auto=update`: schema auto-syncs on startup; be careful mutating entities as it can alter the shared Supabase schema.
- JWT / security is currently configured to `.permitAll()` everywhere (`config/SecurityConfig.java`); don't assume request auth actually enforces anything.
- Registration/DNI lookup (`service/ReniecService.java`) POSTs to the paid `api.consultasperu.com` using a hardcoded token; on any failure it silently returns randomly generated/simulated voter data instead of erroring. Beware of fake rows when testing voter features.
- The only backend test is `VotoSafeApplicationTests` (`@SpringBootTest` contextLoads), so `mvnw.cmd test` boots the full app and needs the live Supabase DB/Ollama.
- Entities are Spanish-named (Candidato, Categoria, Eleccion, Partido, Usuario, Voto, DetalleVoto). DTOs use `snake_case` JSON fields (e.g. `id_eleccion`, `fecha_inicio`).

## Cross-cutting

- Root `READ.md` and `frontend/README.md` are empty/boilerplate; the real wiring lives in `frontend/src/router/AppRouter.tsx` (admin under `/admin`, user voting under `/user`).
- Gotcha: route constants are defined in TWO places that can drift — `AppRouter.tsx` exports its own `ROUTES` object, while `Sidebar.tsx`/`AdminLayout.tsx` import a separate `ADMIN_ROUTES` from `src/router/routes.ts`. When adding/moving a route, update both.
- Lint gate for new frontend code: run `pnpm lint` and `pnpm build` (typecheck) before finishing. No CI config found.