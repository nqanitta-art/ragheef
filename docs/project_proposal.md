# Project Proposal: RAGHEEF (رغيف)

**Team Name:** Vertex Team  
**Product Owner (Contact):** `nqanitta@smail.ucas.edu.ps`  
**Submission Date:** 2026/12/23  
**GitHub Repository Link:** `https://github.com/nqanitta-art/ragheef`

## Team Members

| # | Full Name | Student ID | Scrum Role | Email | GitHub |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | نور محمد كمال قنيطة (Noor Mohammed Kamal Qanitta) | 220230817 | Product Owner | `nqanitta@smail.ucas.edu.ps` | `https://github.com/nqanitta-art` |
| 2 | نور خالد أحمد أبو زايده (Noor Khaled Ahmed Abu Zaida) | 220222394 | Scrum Master | `nabuzaida@smail.ucas.edu.ps` | `https://github.com/nour-abuzaida` |
| 3 | آلاء أحمد محمود الهوبي (Alaa Ahmed Mahmoud Al-Hobi) | 220232638 | Developer | `aalhobe@smail.ucas.edu.ps` | `https://github.com/aalhobe-design` |
| 4 | فرح محمد رجب الحنجوري (Farah Mohammed Rajab El-Hanjouri) | 220230527 | Developer | `felhanjoury@smail.ucas.edu.ps` | `https://github.com/FarahElhanjouri` |

---

## 1. Project Overview
RAGHEEF is a smart bread reservation and supply-coordination platform for Gaza that connects citizens, distribution points, and bakeries in a single workflow. It enables citizens to reserve available bread quotas with unique reservation codes while allowing distribution points and bakeries to manage supply requests, remaining quantities, and pickup confirmations without overbooking.

**Core Competitive Advantage:** Connecting bakeries, distribution points, and citizens through a smart quantity, supply, and reservation management system that prevents overbooking and organizes bread distribution.

## 2. Problem Statement
In Gaza, bread distribution currently relies on inaccurate paper-based reservations and fragmented coordination between bakeries and distribution points. As a result, citizens are forced to wait in long physical queues with unclear real-time availability and uncertainty about whether their reservation is confirmed, while distribution points risk accepting more bookings than the confirmed bakery supply. Additionally, the lack of a unified digital verification mechanism makes it difficult to track pickups and prevent duplicate claims.

## 3. Target Users

| User Type | Description | Goals | Pain Points |
| :--- | :--- | :--- | :--- |
| Primary 1: Citizen | Residents in Gaza seeking daily bread allocations from nearby points. | View available distribution points, check remaining quantities, book a quota, get a unique code, and track pickup status. | Unclear stock availability, overbooked queues, and difficulty verifying reservation status. |
| Primary 2: Distribution Point | Local coordinators managing allocations and receiving bread batches. | Set confirmed reservation caps, review total bookings, request supply from bakeries, and verify pickups once. | Mismatches between requested and delivered quantities, manual logs, and duplicate pickup claims. |
| Secondary: Bakery | Bread producers supplying confirmed batches to distribution points. | Publish available supply, review/adjust/approve supply requests, and set delivery schedules. | Disorganized incoming requests and lack of visibility into downstream reservation demand. |

## 4. Core Features (Must-Have for MVP)

| # | Feature Name | Description (what it does) | User Benefit (why it matters) |
| :--- | :--- | :--- | :--- |
| 1 | Account & Role Management (إدارة الحسابات والصلاحيات) | Separate registration, login, and permissions for Citizen, Bakery, and Distribution Point roles. | Secures the platform and gives each user only the tools they need. |
| 2 | Online Bread Reservation (الحجز الإلكتروني) | Citizens select a distribution point and reserve their required bread quantity online. | Replaces manual queues with a clear, organized booking flow. |
| 3 | Smart Quantity & Auto-Stop Control (إدارة الكميات والتحكم بالحجوزات) | Tracks available, reserved, and remaining loaves automatically and stops bookings when stock hits zero. | Prevents overbooking and keeps reservations tied to real supply. |
| 4 | Supply Request Management (إدارة التوريد) | Distribution points send bread supply requests to bakeries, which can approve, adjust, or reject them. | Aligns bakery output with actual distribution-point demand. |
| 5 | Unique Reservation Code (رقم حجز فريد) | Generates a unique code for every confirmed bread reservation. | Gives citizens and operators a clear reference to track each booking. |
| 6 | Pickup Confirmation (تأكيد الاستلام) | Verifies the reservation code at pickup and marks it as redeemed to prevent duplicate claims. | Guarantees fair distribution and stops double-collection of bread. |

## 5. Additional Features (Nice-to-Have)

| # | Feature Name | Brief Description |
| :--- | :--- | :--- |
| A | Notifications (الإشعارات) | Sends alerts to users about booking confirmations, pickup schedule changes, or supply updates. |
| B | Reports & Statistics (والإحصائيات) | Displays simple summaries of total quantities, reservations, and completed distribution operations. |
| C | Interactive Map / Export (اختياري إضافي) | Shows nearby distribution points on a map or allows exporting daily distribution logs. |

## 6. Technical Stack

| Layer | Item | Choice | Notes / Justification |
| :--- | :--- | :--- | :--- |
| Frontend / Mobile | Client App | Android (Java / Kotlin) | Matches team mobile engineering experience and works well on constrained connections. |
| Backend | REST API | PHP (Laravel) | Fast to structure role-based endpoints, validation, and transactional supply checks. |
| Database | Relational Storage | SQL Server / MySQL / Local Cache | Enforces relational integrity across users, batches, supply requests, and reservations. |
| API | Transport & Auth | REST / Token Auth | Standard JSON contracts verifiable via Postman across mobile and web clients. |
| Dev Tools | Version Control | Git / GitHub | Tracks branches, PRs, and `/docs/project-proposal.md`. |
| Dev Tools | Project Management | GitHub Projects | Organizes backlog items, sprint boards, and issue labels. |
| Dev Tools | Testing | Unit & API Tests | Validates quantity locking, zero-stock cutoffs, and code reuse prevention. |
| Dev Tools | CI/CD (optional) | GitHub Actions | Runs basic lint/build checks on pull requests if time allows. |

## 7. System Architecture
The system follows a layered client-server architecture: Client Apps (Citizen / Distribution Point / Bakery) -> REST API (Laravel) -> Business & Quantity-Lock Service -> Relational Database (with optional notification dispatch). Every reservation or supply-approval action runs inside a transactional check so concurrent bookings cannot exceed confirmed stock.

![RAGHEEF System Architecture](./system-architecture.png)

## 8. Project Timeline

| Sprint | Weeks | Planned Focus / Features |
| :--- | :--- | :--- |
| Sprint 1 | 3-4 | Repository setup, ER/API skeleton, role-based authentication, and base navigation. |
| Sprint 2 | 5-6 | Bakery capacity setup and distribution-point supply request/approval workflow. |
| Sprint 3 | 7-8 | Citizen browsing, linked quantity deduction, auto-stop at zero, and unique codes. |
| Sprint 4 | 9-10 | Pickup verification, duplicate-claim prevention, and status/notification updates. |
| Sprint 5 | 11-12 | End-to-end integration, edge-case bug fixes, security checks, and test coverage push. |
| Sprint 6 | 13-14 | Final testing and presentation prep. |

## 9. Success Criteria
- All core features are implemented and working.
- Users can complete primary workflows without errors.
- Code is well-documented and maintainable.
- Test coverage is at least 70%.
- Application is responsive and user-friendly.
- Security best practices are followed.

## 10. Risks and Mitigation

| # | Risk | Likelihood | Impact | Mitigation Plan |
| :--- | :--- | :---: | :---: | :--- |
| 1 | Race conditions during peak reservations | M | H | Use atomic database transactions and conditional stock updates on booking confirmation. |
| 2 | Scope creep (payments, delivery, AI) | M | H | Enforce strict MVP boundaries and defer map polish or exports to nice-to-have sprints. |
| 3 | Connectivity drops / environment friction | H | M | Keep payloads lightweight, document local setup steps, and test against seeded API mocks. |
| 4 | Uneven teammate availability across sprints | M | M | Break tasks into small PRs, pair on blockers early, and track velocity in GitHub Projects. |

## 11. Team Roles and Responsibilities

| Member Name | Role / Primary Focus | Main Responsibilities |
| :--- | :--- | :--- |
| نور محمد كمال قنيطة (Noor Mohammed Kamal Qanitta) | Product Owner | Manages product backlog, defines priorities, accepts completed work, and submits the proposal. |
| نور خالد أحمد أبو زايده (Noor Khaled Ahmed Abu Zaida) | Scrum Master | Facilitates Scrum ceremonies, removes blockers, tracks progress, and implements assigned features. |
| آلاء أحمد محمود الهوبي (Alaa Ahmed Mahmoud Al-Hobi) | Developer - Backend & DB | Builds API endpoints, relational schema, transactional quantity locks, and auth middleware. |
| فرح محمد رجب الحنجوري (Farah Mohammed Rajab El-Hanjouri) | Developer - Mobile UI | Implements role-based screens, reservation flows, code verification UI, and integration tests. |

## 12. Final Deliverables
- Working application
- Source code on GitHub
- Documentation (`/docs`)
- Test suite
- Presentation slides
- Demo video

## Team Approval
- نور خالد أحمد أبو زايده — December 23, 2026
- آلاء أحمد محمود الهوبي — December 23, 2026
- فرح محمد رجب الحنجوري — December 23, 2026
- نور محمد كمال قنيطة — December 23, 2026