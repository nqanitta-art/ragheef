# RAGHEEF: Product Backlog

Full stories and acceptance criteria: [user-stories.md](user-stories.md)

## Summary

| Priority | Stories | Points |
|---|---|---|
| must-have | 12 | 45 |
| should-have | 4 | 12 |
| nice-to-have | 4 | 21 |
| **Total** | **20** | **78** |

Setup task TASK-01 (2 points) is counted separately.

## must-have

| ID | Story | Role | Points | Sprint | Depends on |
|---|---|---|---|---|---|
| US-01 | Account Registration | new user | 5 | 1 | TASK-01 |
| US-02 | Login and Logout | registered user | 3 | 1 | US-01 |
| US-03 | Role-Based Access | registered user | 3 | 1 | US-02 |
| US-04 | Publish Bakery Supply | Bakery manager | 3 | 2 | US-03 |
| US-05 | Send Supply Request | Distribution Point coordinator | 5 | 2 | US-04 |
| US-06 | Review Supply Request | Bakery manager | 5 | 2 | US-05 |
| US-07 | Open Reservations | Distribution Point coordinator | 3 | 3 | US-06 |
| US-08 | Browse Distribution Points | Citizen | 3 | 3 | US-07 |
| US-09 | Reserve Bread | Citizen | 5 | 3 | US-08 |
| US-10 | Prevent Overbooking | Distribution Point coordinator | 3 | 3 | US-09 |
| US-11 | Unique Reservation Code | Citizen | 2 | 4 | US-09 |
| US-12 | Confirm Pickup | Distribution Point coordinator | 5 | 4 | US-11 |

## should-have

| ID | Story | Role | Points | Sprint | Depends on |
|---|---|---|---|---|---|
| US-13 | Cancel Reservation | Citizen | 3 | 4 | US-09 |
| US-14 | Track Reservation Status | Citizen | 3 | 4 | US-11 |
| US-15 | Delivery Schedule | Bakery manager | 3 | 5 | US-06 |
| US-16 | Confirm Batch Receipt | Distribution Point coordinator | 3 | 5 | US-06, US-07 |

## nice-to-have

| ID | Story | Role | Points | Sprint | Depends on |
|---|---|---|---|---|---|
| US-17 | Notifications | Citizen | 5 | 6 | US-11, US-15 |
| US-18 | Reports and Statistics | Distribution Point coordinator | 5 | 6 | US-12 |
| US-19 | Distribution Points Map | Citizen | 8 | 6 | US-08 |
| US-20 | Export Distribution Log | Distribution Point coordinator | 3 | 6 | US-12 |

## Sprint Plan

| Sprint | Weeks | Goal | Items | Points |
|---|---|---|---|---|
| 1 | 3-4 | Users can register, log in and see their role's screens | TASK-01, US-01, US-02, US-03 | 13 |
| 2 | 5-6 | Points can request bread and bakeries can respond | US-04, US-05, US-06 | 13 |
| 3 | 7-8 | Citizens can reserve without overbooking | US-07, US-08, US-09, US-10 | 14 |
| 4 | 9-10 | Citizens get a code and pickup is verified once | US-11, US-12, US-13, US-14 | 13 |
| 5 | 11-12 | Delivery tracking, integration and bug fixing | US-15, US-16 | 6 |
| 6 | 13-14 | Final testing and presentation; nice-to-have only if time permits | US-17, US-18, US-19, US-20 | 21 |
