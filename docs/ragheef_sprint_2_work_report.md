# RAGHEEF — Sprint 2 Work Report

- **Project:** RAGHEEF (Bread Reservation & Supply-Coordination Platform) — Android Mobile App + Laravel REST API (No Web Frontend)
- **Team:** Vertex Team
- **Roles:**
  - Product Owner: Noor Mohammed Kamal Qanitta (`nqanitta-art`)
  - Scrum Master: Noor Khaled Abu Zaida (`nour-abuzaida`)
  - Developer (Backend & DB): Alaa Ahmed Mahmoud Al-Hobi (`aalhobe-design`)
  - Developer (Mobile UI): Farah Mohammed Rajab El-Hanjouri (`FarahElhanjouri`)
- **Sprint:** Sprint 2
- **Single Source of Truth (SSOT):** 20 User Stories (Backlog & GitHub Issues aligned)
- **Sprint 2 Goal:** Stabilize the core database and mobile-only Laravel REST API structure, complete user authentication and RBAC, and implement base Android navigation with initial API integration.

---

## 1. Daily Standup Meeting Minutes (Sprint 2)

| Day / Date | Member | Yesterday's Progress | Today's Plan | Blockers |
|---|---|---|---|---|
| Day 1 | Noor Qanitta (PO) | Reviewed Sprint 1 outputs and locked 20-story SSOT | Align Sprint 2 issues and labels | None |
| Day 1 | Noor Abu Zaida (SM) | Archived `docs/ragheef_sprint_1_work_report.md` | Set up Sprint 2 milestone and project board | None |
| Day 1 | Alaa Al-Hobi (Backend) | Prepared local Laravel environment | Start ER diagram and initial migrations | None |
| Day 1 | Farah El-Hanjouri (Mobile UI) | Reviewed screen flows for all three roles | Draft initial Login and Register screens | None |
| Day 3 | Noor Qanitta (PO) | Verified issue titles and assignees | Review acceptance criteria for Auth and RBAC stories | Minor delay linking a few PRs |
| Day 3 | Noor Abu Zaida (SM) | Tracked Sprint 2 board progress | Remind team of branch and PR conventions | Slight label naming inconsistency |
| Day 3 | Alaa Al-Hobi (Backend) | Completed core migrations | Build Auth endpoints and mobile token issuance | None |
| Day 3 | Farah El-Hanjouri (Mobile UI) | Finished login screen layouts | Connect role-based base navigation | Awaiting final JSON response schema |
| Day 6 | Noor Qanitta (PO) | Approved initial review deliverables | Prepare Sprint 2 closeout checklist | None |
| Day 6 | Noor Abu Zaida (SM) | Audited merged PRs | Compile standup notes for Sprint 2 report | None |
| Day 6 | Alaa Al-Hobi (Backend) | Tested Auth and RBAC in Postman | Document mobile API endpoints for the team | None |
| Day 6 | Farah El-Hanjouri (Mobile UI) | Verified role-based routing | Handle error and loading states in the UI | None |

---

## 2. Completed Tasks Report (Sprint 2)

| Task / Story ID | Task Description | Assignee | Start Date | End Date | Status |
|---|---|---|---|---|---|
| `S2-TASK-01` | Configure Sprint 2 milestone/board and align labels with 20-story SSOT | Noor Abu Zaida (`nour-abuzaida`) / Noor Qanitta (`nqanitta-art`) | Sprint 2 - Day 1 | Sprint 2 - Day 2 | Done |
| `S2-TASK-02` | Design initial ER diagram and database migrations (Users, Roles, Core Entities) | Alaa Al-Hobi (`aalhobe-design`) | Sprint 2 - Day 1 | Sprint 2 - Day 4 | Done |
| `S2-TASK-03` | Implement mobile-only Laravel API (Register, Login, Token Auth, RBAC Middleware) | Alaa Al-Hobi (`aalhobe-design`) | Sprint 2 - Day 3 | Sprint 2 - Day 7 | Done |
| `S2-TASK-04` | Build Android Auth screens and role-based base navigation | Farah El-Hanjouri (`FarahElhanjouri`) | Sprint 2 - Day 2 | Sprint 2 - Day 7 | Done |
| `S2-TASK-05` | Initial UI-to-API integration and endpoint verification via Postman | Alaa Al-Hobi (`aalhobe-design`) & Farah El-Hanjouri (`FarahElhanjouri`) | Sprint 2 - Day 6 | Sprint 2 - Day 9 | Done |
| `S2-TASK-06` | Review and approve Sprint 2 deliverables and compile submission report | Noor Qanitta (`nqanitta-art`) & Noor Abu Zaida (`nour-abuzaida`) | Sprint 2 - Day 8 | Sprint 2 - Day 10 | Done |

---

## 3. Issues, Proposed Solutions & Adopted Resolution

| Issue / Problem | Proposed Solutions | Adopted Resolution |
|---|---|---|
| Ambiguity around backend scope (potential web dashboard) | 1. Add a lightweight web UI<br>2. Keep Laravel strictly as a mobile-only REST API<br>3. Defer any admin UI to a later phase | **Adopted:** Keep Laravel strictly as a JSON REST API for the Android app with no web frontend, and document this explicitly. |
| Label and assignee inconsistencies across role-based stories | 1. Recreate all issues from scratch<br>2. Standardize label taxonomy and reassign directly<br>3. Keep all issues assigned to one account | **Adopted:** Standardize labels (`sprint-2`, `role:*`, `area:mobile`) and map assignees by role under the 20-story SSOT. |
| Response field mismatches between Backend and Android during initial integration | 1. Patch app logic per screen<br>2. Agree on a unified JSON contract and Postman collection<br>3. Rely on static mock data only | **Adopted:** Enforce a unified JSON contract for Auth/RBAC and verify it in Postman before final merge. |
| Line-ending (`LF`/`CRLF`) warnings and Git upload friction on Windows | 1. Disable Git warnings globally<br>2. Enforce `Branch -> Commit -> PR -> Merge` and inspect `Files changed`<br>3. Push directly to `main` | **Adopted:** Use dedicated branches and PRs, verifying file paths (`docs/...`) before merging. |