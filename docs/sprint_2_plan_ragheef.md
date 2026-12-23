# Sprint 2 Plan — RAGHEEF (Vertex Team)

## Sprint Information
* **Sprint Number:** 2
* **Duration:** 2 weeks (Posted: Dec 14 | Due: Dec 25)
* **Team:** Vertex Team (Android Mobile App + Laravel REST API — No Web Frontend)
* **Single Source of Truth (SSOT):** 20 User Stories (Backlog & GitHub Issues aligned)
* **Team Capacity:** ~20 hours (4 members × 2 weeks × ~3 hrs/week × 0.8 focus factor; target ~10–15 story points)

## Sprint Goal
Complete the core mobile authentication, role-based access (RBAC), initial database migrations, and role-based Android navigation foundation so the team has a testable mobile increment backed by the Laravel REST API.

## Selected User Stories & Task Breakdown

### Story / Scope Item S2-01: Repository, Board & SSOT Alignment
* **Points:** 2
* **Assigned to:** Noor Qanitta (`nqanitta-art` — PO), Noor Abu Zaida (`nour-abuzaida` — SM)
* **Priority:** Must-Have
* **Tasks:**
  * [ ] Align GitHub Issues, labels (`sprint-2`, `role:*`, `area:mobile`), and Sprint 2 milestone with the 20-story SSOT — Noor Qanitta
  * [ ] Update Kanban board columns (`Backlog`, `Sprint Backlog / To Do`, `In Progress`, `Review`, `Done`) and link PRs — Noor Abu Zaida
  * [ ] Commit and merge `docs/ragheef_sprint_2_work_report.md` via PR — Noor Abu Zaida

### Story / Scope Item S2-02: Database Schema & Mobile API Auth/RBAC
* **Points:** 5
* **Assigned to:** Alaa Al-Hobi (`aalhobe-design` — Backend & DB)
* **Priority:** Must-Have
* **Tasks:**
  * [ ] Finalize ER diagram and Laravel migrations for users, roles, and core entities (mobile-only scope) — Alaa Al-Hobi
  * [ ] Implement registration, login, token auth, and RBAC middleware returning consistent JSON — Alaa Al-Hobi
  * [ ] Verify endpoints and error/edge cases in Postman — Alaa Al-Hobi

### Story / Scope Item S2-03: Android Auth Screens & Role-Based Navigation
* **Points:** 5
* **Assigned to:** Farah El-Hanjouri (`FarahElhanjouri` — Mobile UI)
* **Priority:** Must-Have
* **Tasks:**
  * [ ] Build login/registration screens and input validation on Android — Farah El-Hanjouri
  * [ ] Implement role-based base navigation (Citizen, Distribution Point, Bakery) — Farah El-Hanjouri
  * [ ] Integrate initial API responses with loading and error states — Farah El-Hanjouri

## Definition of Done
* [ ] All selected Sprint 2 tasks and acceptance criteria verified
* [ ] Code follows team standards and passes manual/API checks (JSON contract verified)
* [ ] Pull request reviewed by at least one teammate and merged to `main` (no direct pushes to `main`)
* [ ] Product Owner verified; no web-frontend references in docs or issues

## Sprint Schedule & Ceremonies
* **Daily Standup:** 3x/week (Mon/Wed/Fri), max 15 minutes — each member answers: (1) completed since last standup, (2) next today, (3) blockers.
* **Sprint Review (Demo):** Live demo of working mobile auth + API responses (no slides).
* **Sprint Retrospective:** Team + SM only — what went well, what didn't, action items for Sprint 3.

## Risks & Mitigation
* **JSON contract mismatch between Laravel API and Android:** Lock response schema early and share a Postman collection.
* **Git/PR & branch conflicts:** Pull `main` regularly, keep PRs small, and review `Files changed` before merge.
* **Coursework & exam load:** Keep story selection realistic and re-prioritize Must-Have stories first.

## Communication Plan
* **GitHub Issues & PRs:** Technical decisions, bug tracking, and code reviews.
* **Team Chat (WhatsApp/Telegram):** Quick coordination, standup reminders, and blocker alerts.

**Prepared by:** Noor Mohammed Kamal Qanitta (`nqanitta-art` — PO) & Noor Khaled Abu Zaida (`nour-abuzaida` — SM)  
**Target Delivery:** December 25