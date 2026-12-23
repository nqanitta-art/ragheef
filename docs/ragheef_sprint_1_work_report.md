# Sprint 1 Work Report — RAGHEEF (رغيف)

* **Team Name:** Vertex Team

* **Project:** RAGHEEF (Bread Reservation & Supply-Coordination Platform)

* **Sprint Duration:** Sprint 1 (Weeks 3–4)

* **Sprint Goal:** Completed foundational repository, documentation, mobile-only Laravel REST API/DB skeleton, authentication & RBAC endpoints, and Android auth/navigation screens.

* **Report Date:** December 23, 2026

* **Repository:** `https://github.com/nqanitta-art/ragheef`

* **Overall Sprint Status:** Completed (100% of Sprint 1 scope delivered)

## Team Members

| Member Name | Scrum Role | Primary Focus | GitHub | 
| ----- | ----- | ----- | ----- | 
| Noor Mohammed Kamal Qanitta | Product Owner | Backlog, priorities, acceptance criteria, SSOT alignment | `nqanitta-art` | 
| Noor Khaled Ahmed Abu Zaida | Scrum Master | Scrum ceremonies, board tracking, blockers, reporting | `nour-abuzaida` | 
| Alaa Ahmed Mahmoud Al-Hobi | Developer | Backend & DB (Mobile-only Laravel REST API, ER/migrations, auth, RBAC) | `aalhobe-design` | 
| Farah Mohammed Rajab El-Hanjouri | Developer | Mobile UI (Android layouts & role-based navigation) | `FarahElhanjouri` | 

## 1. Daily Standup Meeting Minutes (Sprint 1)

| Date | Member | Yesterday (Completed) | Today (Planned) | Blockers / Impediments | 
| ----- | ----- | ----- | ----- | ----- | 
| Week 3, Day 1 | Noor Qanitta (PO) | Finalized Phase 1 proposal & backlog structure | Commit docs to `main` & prepare GitHub labels | None | 
| Week 3, Day 1 | Noor Abu Zaida (SM) | Set up GitHub Project board & Sprint 1 columns | Configure milestones & issue templates | Aligning team estimation scale | 
| Week 3, Day 1 | Alaa Al-Hobi (Backend) | Initialized mobile-only Laravel REST API skeleton & DB config | Design auth & role migration schema | Confirming token auth middleware details | 
| Week 3, Day 1 | Farah El-Hanjouri (UI) | Reviewed wireframes for auth & role dashboards | Build registration & login XML layouts | Waiting on final API response format | 
| Week 3, Day 5 | Noor Qanitta (PO) | Reviewed Sprint 1 issues & labels | Verify acceptance criteria for Stories #1–#3 | `gh` CLI missing on local UCRT64 | 
| Week 3, Day 5 | Noor Abu Zaida (SM) | Tracked PRs & moved setup items to In Progress | Follow up on RBAC edge cases | Story-count mismatch (18 issues vs. 20 in backlog) | 
| Week 3, Day 5 | Alaa Al-Hobi (Backend) | Implemented registration, login & RBAC middleware | Test JSON responses, 403 guards & logout in Postman | Local env/DB connection variance | 
| Week 3, Day 5 | Farah El-Hanjouri (UI) | Completed auth screens & role navigation draft | Connect screens to API/mock responses | Assignee mapping needed on GitHub | 
| Week 4, Day 10 | All Team Members | Completed docs sync, mobile API auth/RBAC, and Android UI | Finalize Sprint 1 demo, close #1–#3 & archive report | None | 

## 2. Completed Tasks Report

| Task / Story ID | Task / Story Title | Assigned To | Start Date | End Date | Status | 
| ----- | ----- | ----- | ----- | ----- | ----- | 
| DOC-01 | Proposal, Product Backlog & User Stories (`/docs` SSOT) | Noor Qanitta (PO) | Week 3, Day 1 | Week 3, Day 3 | Done | 
| TASK-01 | Repository setup, GitHub labels, milestones & Sprint 1 board | Noor Abu Zaida (SM) & Noor Qanitta (PO) | Week 3, Day 1 | Week 3, Day 4 | Done | 
| Story #1 | User Registration (Mobile API JSON + Android Screen) | Alaa Al-Hobi (Backend) & Farah El-Hanjouri (UI) | Week 3, Day 3 | Week 3, Day 7 | Done | 
| Story #2 | User Login & Role-Based Redirection | Alaa Al-Hobi (Backend) & Farah El-Hanjouri (UI) | Week 3, Day 6 | Week 4, Day 3 | Done | 
| Story #3 | Role-Based Access Control (RBAC) & Base Navigation | Alaa Al-Hobi (Backend) & Farah El-Hanjouri (UI) | Week 4, Day 1 | Week 4, Day 8 | Done | 
| REP-01 | Sprint 1 Work Report & Daily Standup Minutes | Noor Abu Zaida (SM) | Week 4, Day 8 | Week 4, Day 10 | Done | 

## 3. Issues Encountered, Proposed Solutions & Adopted Resolution

| Issue Encountered | Proposed Solutions | Adopted Resolution | 
| ----- | ----- | ----- | 
| GitHub CLI (`gh`) not found in UCRT64/Git Bash | (a) Install `gh` via `winget`, (b) Create labels/issues via GitHub Web UI | Used GitHub Web UI for immediate setup, with `winget` noted for later CLI automation | 
| Backlog vs. GitHub Issues count mismatch (20 vs. 18 stories) | (a) Add missing split issues on GitHub, (b) Align `product-backlog.md` & `user-stories.md` to 18 stories as SSOT | Standardized on the 18 GitHub issues as the single source of truth (SSOT) and updated docs to match | 
| All 18 issues initially assigned to `FarahElhanjouri` | (a) Leave as-is for review, (b) Reassign by role (`area: backend` to Alaa, `area: frontend` to Farah, PO/SM oversight) | Reassigned issues according to team roles and fixed the stray `[` typo in Story #10 title | 
| Scope clarity on web vs. mobile | (a) Build a separate web dashboard, (b) Keep Laravel strictly as a JSON REST API for Android | Confirmed mobile-only scope: Laravel serves JSON endpoints for Android with zero web UI | 
| Doc updates not immediately visible / branch friction | (a) Force-push to `main`, (b) Use feature branches + PRs + hard browser refresh (`Ctrl+F5`) | Enforced feature branches + PR workflow and verified commits via `git log` / Incognito cache bypass | 
