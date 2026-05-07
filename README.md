# Vanessa Healthcare Platform

This repository contains a Spring Boot backend and a React/Vite frontend for a small healthcare management prototype.

## What is included

- Authentication for patients and doctors
- Patient and doctor dashboards
- Appointment scheduling and availability management
- Medical records
- Profile pages
- Seed data for development/demo mode

## Documentation

- [Phase 2 to Phase 4 report](docs/project-phases.md)
- [Software test plan](docs/test-plan.md)
- [SVN setup notes](docs/version-control-svn.md)

## Run with Docker

1. Start Docker.
2. Run `docker compose up --build`.
3. Open the frontend in the browser at `http://localhost:8082`.

The backend uses the `seed` profile in the compose setup so the demo data is loaded automatically.

## Demo credentials

Use these seeded accounts when running the app with the demo database:

| Role | Email | Password |
| --- | --- | --- |
| Doctor | `sarah.mutesi@dhams.com` | `Doctor@123` |
| Doctor | `james.mugisha@dhams.com` | `Doctor@123` |
| Doctor | `aline.umutoni@dhams.com` | `Doctor@123` |
| Doctor | `patrick.niyonsenga@dhams.com` | `Doctor@123` |
| Patient | `vanessa.uwimana@dhams.com` | `Patient@123` |
| Patient | `john.doe@dhams.com` | `Patient@123` |
| Patient | `aimee.mukamana@dhams.com` | `Patient@123` |
| Patient | `eric.habimana@dhams.com` | `Patient@123` |

There is no seeded admin account in the demo data.

## Vercel Hosting

This repo is set up so the React frontend can be deployed on Vercel as a single-page app.

1. Let Vercel use the root [vercel.json](C:\Users\afany\Desktop\Projects\vanessa\vercel.json) file.
2. Add the environment variable `VITE_API_BASE_URL` to point at your deployed backend, for example `https://your-backend.example.com/api`.

The Vercel config also includes the SPA rewrite so direct page refreshes work on routes like `/login`, `/patient/dashboard`, and `/doctor/dashboard`.
