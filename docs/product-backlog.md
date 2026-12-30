# RAGHEEF: Product Backlog

Full stories and acceptance criteria: [user-stories.md](user-stories.md)

## Summary

| Priority | Stories | Points |
|---|---|---|
| must-have | 12 | 46 |
| should-have | 3 | 9 |
| nice-to-have | 3 | 18 |
| **Total** | **18** | **73** |

Setup task `TASK-01` (2 points) is counted separately.

## must-have

| ID | Story | Role | Points | Sprint | Depends on |
|---|---|---|---|---|---|
| US-01 | User Registration | new user | 5 | 1 | TASK-01 |
| US-02 | Login and Logout | registered user | 3 | 1 | US-01 |
| US-03 | Role-Based Access Control | registered user | 3 | 1 | US-02 |
| US-04 | Citizen Profile & Family Size | Citizen | 2 | 2 | US-03 |
| US-05 | Seller Location Profile & Crowd Status | Seller | 3 | 2 | US-03 |
| US-06 | Record Allocations & Received Quantities | Seller | 5 | 3 | US-05 |
| US-07 | Browse Bread Availability & Locations | Citizen | 3 | 3 | US-06 |
| US-08 | Family-Based Daily Reservation | Citizen | 5 | 4 | US-04, US-07 |
| US-09 | Atomic Stock Deduction & Overbooking Prevention | Seller | 5 | 4 | US-08 |
| US-10 | Unique Reservation Code Generation | Citizen | 2 | 4 | US-08 |
| US-12 | Cancel Reservation | Citizen | 3 | 5 | US-08 |
| US-13 | Verify Code & Confirm Handover | Seller | 5 | 5 | US-10, US-11 |

## should-have

| ID | Story | Role | Points | Sprint | Depends on |
|---|---|---|---|---|---|
| US-11 | View Active Reservations Dashboard | Seller | 3 | 4 | US-10 |
| US-14 | Track Reservation Status & Offline Viewing | Citizen | 3 | 5 | US-10, US-12, US-13 |
| US-15 | Reservation Expiration Handling | Seller | 3 | 5 | US-13 |

## nice-to-have

| ID | Story | Role | Points | Sprint | Depends on |
|---|---|---|---|---|---|
| US-16 | Push Notifications | Citizen / Seller | 5 | 6 | US-12, US-13 |
| US-17 | Basic Reports & Statistics | Seller | 5 | 6 | US-06, US-13 |
| US-18 | Interactive Map | Citizen | 8 | 6 | US-07 |

## Sprint Plan

| Sprint | Weeks | Goal | Items | Points |
|---|---|---|---|---|
| 1 | 3–4 | Project setup, users can register, log in, and see their role's screens | TASK-01, US-01, US-02, US-03 | 13 |
| 2 | 5–6 | Citizen and seller profiles, family size, location & crowd management | US-04, US-05 | 5 |
| 3 | 7–8 | Sellers record allocations/stock; citizens browse availability | US-06, US-07 | 8 |
| 4 | 9–10 | Family-based daily reservations, atomic stock deduction, unique codes, and active list | US-08, US-09, US-10, US-11 | 15 |
| 5 | 11–12 | Cancellation rules, handover verification, offline status tracking, and expiration | US-12, US-13, US-14, US-15 | 14 |
| 6 | 13–14 | Final testing, polish, and presentation; nice-to-have only if time permits | US-16, US-17, US-18 | 18 |
