# Project Proposal: RAGHEEF (رغيف)

**Team Name:** Vertex Team  
**Product Owner (Contact):** `nqanitta@smail.ucas.edu.ps`  
**Submission Date:** 2026/12/23  
**GitHub Repository Link:** `https://github.com/nqanitta-art/ragheef`

## Team Members

| # | Full Name | Student ID | Scrum Role | Email | GitHub |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | نور محمد كمال قنيطة (Noor Mohammed Kamal Qanitta) | 220230817 | Product Owner | `nqanitta@smail.ucas.edu.ps` | `https://github.com/nqanitta-art` |
| 2 | نور خالد أحمد أبو زايده (Nour Khaled Ahmed Abu Zaida) | 220222394 | Scrum Master | `nabuzaida@smail.ucas.edu.ps` | `https://github.com/nour-abuzaida` |
| 3 | آلاء أحمد محمود الهوبي (Alaa Ahmed Mahmoud Al-Hobi) | 220232638 | Developer | `aalhobe@smail.ucas.edu.ps` | `https://github.com/aalhobe-design` |
| 4 | فرح محمد رجب الحنجوري (Farah Mohammed Rajab El-Hanjouri) | 220230527 | Developer | `felhanjoury@smail.ucas.edu.ps` | `https://github.com/FarahElhanjouri` |

---

## 1. Project Overview
RAGHEEF is an Android application designed to manage the distribution of WFP-supported bread in Gaza through bakeries and distribution points. It allows citizens to check bread availability and reserve their daily family quota from one selected location before visiting it.
The application also enables sellers to record the bread quantities allocated to their locations and confirm the quantities actually received, track reservations, update stock availability, and confirm bread collection using unique reservation codes. The system applies daily reservation limits based on family size and prevents reservations from exceeding the available quantities.
RAGHEEF aims to organize the distribution process, reduce unnecessary queues, and improve the management and tracking of supported bread quantities.

**Core Competitive Advantage:** Connecting bakeries, distribution points, and citizens through a smart quantity, supply, and reservation management system that prevents overbooking and organizes bread distribution.

## 2. Problem Statement
The distribution of WFP-supported bread in Gaza faces challenges due to the lack of a reliable system for managing available quantities and reservations. Citizens often have to visit bakeries or distribution points and wait in long queues without knowing whether bread is still available. In some cases, the available quantity runs out before they receive their share.
On the operational side, managing allocated quantities, reservations, and bread handovers manually makes it difficult to track distribution accurately and prevent duplicate reservations or collection. RAGHEEF addresses these problems by providing a system for checking availability, managing family-based reservations, tracking quantities, and confirming bread collection.

## 3. Target Users

| User Type | Description | Goals | Pain Points |
| :--- | :--- | :--- | :--- |
| Primary 1: Citizen | A person who uses the application to reserve WFP-supported bread for their family. | Check bread availability, choose a bakery or distribution point, reserve the daily family quota, and collect bread. | Long queues, lack of information about available quantities, and wasted time visiting locations where bread has run out. |
| Primary 2: Seller | A bakery or distribution point responsible for distributing WFP-supported bread. | Manage allocated and received quantities, monitor reservations, update availability, and confirm bread collection. | Difficulty tracking quantities, organizing reservations, and preventing duplicate collection through manual procedures. |

## 4. Core Features (Must-Have for MVP)

| # | Feature Name | Description (what it does) | User Benefit (why it matters) |
| :--- | :--- | :--- | :--- |
| 1 | User Authentication and Profile Management | Allows citizens and sellers to register and log in. Citizen profiles include family size, while seller accounts are associated with a bakery or distribution point. | Ensures that each user accesses the functions and information related to their role. |
| 2 | Bread Availability and Location Management | Displays bakeries and distribution points, their available bread quantities, stock status, and crowd status. | Helps citizens choose a suitable location before visiting it. |
| 3 | Family-Based Daily Reservation | Allows citizens to reserve their family's daily quota from one selected location. Families of 1–5 members can reserve one bundle, while families with more than 5 members can reserve two bundles per day. | Organizes reservations according to family size and prevents exceeding the daily quota. |
| 4 | Allocation and Stock Management | Allows sellers to manage approved bread allocations, record received quantities, and track reserved, available, and delivered quantities. | Keeps stock records accurate and prevents reservations from exceeding available bread. |
| 5 | Reservation and Cancellation Management | Creates reservations with unique codes, tracks reservation statuses, and allows citizens to cancel reservations before the collection deadline. Cancelled reservations are removed from the active reservation list, and their quantities are returned to available stock. However, the family's daily quota is not restored after cancellation. | Helps citizens and sellers manage reservations and keeps available quantities updated. |
| 6 | Reservation Verification and Bread Handover | Allows sellers to verify reservation codes and confirm bread collection. The system checks reservation status and prevents repeated handovers. | Ensures that each reservation is used only once and bread is handed over to the correct reservation holder. |

**Reservation Statuses:**
Each reservation can have one of the following statuses:
- **CONFIRMED:** The reservation has been successfully created.
- **CANCELLED:** The citizen cancelled the reservation before the collection deadline.
- **EXPIRED:** The collection deadline has passed without completing the handover.
- **DELIVERED:** The seller verified the reservation and confirmed bread collection.

## 5. Additional Features (Nice-to-Have)

| # | Feature Name | Brief Description |
| :--- | :--- | :--- |
| A | Notifications | Sends notifications to citizens about reservation confirmations and important reservation updates. Sellers are notified when a reservation is cancelled. |
| B | Reports & Statistics | Provides sellers with basic reports about allocated, received, reserved, delivered, and remaining bread quantities. |
| C | Interactive Map | Displays bakeries and distribution points on a map to help citizens identify their locations. |

## 6. Technical Stack

| Layer | Item | Choice | Notes / Justification |
| :--- | :--- | :--- | :--- |
| Development Environment | IDE | Android Studio | Official IDE for building, debugging, and testing native Android applications. |
| Mobile Application | Android Development | Java | Developing the application for citizens and sellers. |
| User Interface | Layout Design | XML | Designing the application screens and user interfaces. |
| Local Database | Data Storage | Room Database (SQLite) | Storing locally cached data for access when the internet is unavailable. |
| Authentication | User Authentication | Firebase Authentication | Managing user registration and login. |
| Cloud Database | Data Management | Cloud Firestore | Storing and synchronizing user profiles, locations, allocations, stock, and reservations. |
| Backend Logic | Business Operations | Cloud Functions for Firebase | Handling reservation creation, cancellation, stock updates, and collection validation securely. |
| Notifications | Push Notifications | Firebase Cloud Messaging (FCM) | Sending reservation-related notifications to citizens and sellers. |
| Media Storage | Image Storage | Cloudinary | Storing and managing application images. |
| Dev Tools | Version Control | Git / GitHub | Managing source code and team collaboration. |
| Dev Tools | Project Management | GitHub Projects | Organizing tasks, issues, and sprint progress. |
| Dev Tools | Testing | JUnit, Android Testing Tools, Firebase Emulator Suite | Testing application logic, reservation rules, and Firebase operations. |
| Dev Tools | CI/CD (optional) | GitHub Actions | Automating basic build and testing checks. |

## 7. System Architecture
RAGHEEF follows an Android architecture. The application is developed using Java and XML, with Room Database used for local data caching. Firebase Authentication manages user accounts, while Cloud Firestore stores and synchronizes the main application data.

Cloud Functions handle important operations such as creating and cancelling reservations, updating stock quantities, and validating bread collection. These operations are processed on the server to prevent duplicate reservations and ensure that bookings do not exceed available stock. Firebase Cloud Messaging is used for notifications, while Cloudinary stores application images.

![RAGHEEF System Architecture](./system-architecture.jpeg)

## 8. Project Timeline

| Sprint | Weeks | Planned Focus / Features |
|---|---|---|
| Sprint 1 | 3–4 | Project setup, requirements analysis, GitHub setup, ERD, database design, and Firebase configuration. |
| Sprint 2 | 5–6 | User registration, login, citizen and seller profiles, and location management. |
| Sprint 3 | 7–8 | Bread allocations, received quantities, stock management, and availability display. |
| Sprint 4 | 9–10 | Family-based reservations, daily quota validation, unique reservation codes, and stock deduction. |
| Sprint 5 | 11–12 | Reservation cancellation, collection verification, notifications, and basic reports. |
| Sprint 6 | 13–14 | System integration, security rules, testing, bug fixing, documentation, and final demonstration. |

## 9. Success Criteria
The project will be considered successful if:
- All core features are implemented and working.
- Users can complete primary workflows without errors.
- Code is well-documented and maintainable.
- Test coverage is at least 70%.
- Application is responsive and user-friendly.
- Security best practices are followed.
- **Project-specific:** Citizens can view the available WFP-supported bread quantities, and each family can reserve only its permitted daily quota from one selected location without exceeding available stock.
- **Project-specific:** Each confirmed reservation has a unique reservation code, can be collected only once, and stock quantities are updated accurately after reservations, cancellations, and handovers.
- **Project-specific:** Cancelled and expired reservations cannot be used for collection, and user data is protected through Firebase Authentication and Firestore Security Rules.

## 10. Risks and Mitigation

| # | Risk | Likelihood | Impact | Mitigation Plan |
|---|---|---|---|---|
| 1 | Simultaneous reservation requests | M | H | Use server-side validation and Firestore transactions to prevent overbooking. |
| 2 | Internet connectivity interruptions | H | H | Cache previously retrieved data using Room. Require an internet connection for confirmed reservations and collection operations. |
| 3 | Incorrect family-size information | M | H | Define a family verification process and restrict unauthorized changes to family information. |
| 4 | Incorrect stock records | M | H | Track approved allocations, received, reserved, available, and delivered quantities separately. |
| 5 | Unauthorized access to user data | M | H | Use Firebase Authentication and Firestore Security Rules to restrict access. |
| 6 | Duplicate reservation or collection attempts | M | H | Validate family quotas, reservation status, location, and unique reservation codes on the server. |
| 7 | Notification delivery failure | M | M | Keep reservation information updated in Firestore so sellers can view changes even if a push notification fails. |
| 8 | Scope creep | M | H | Keep development focused on the two main user roles and the agreed MVP features. |

## 11. Team Roles and Responsibilities

| Member Name | Role / Primary Focus | Main Responsibilities |
| :--- | :--- | :--- |
| نور محمد كمال قنيطة (Noor Mohammed Kamal Qanitta) | Product Owner | Manages product backlog, defines priorities, accepts completed work, and submits the proposal. |
| نور خالد أحمد أبو زايده (Nour Khaled Ahmed Abu Zaida) | Scrum Master | Facilitates Scrum ceremonies, removes blockers, tracks progress, and implements assigned features. |
| آلاء أحمد محمود الهوبي (Alaa Ahmed Mahmoud Al-Hobi) | Developer - Backend & DB | Designs and manages the Firestore database structure, develops Cloud Functions, implements reservation and stock validation, and configures Firebase security rules. |
| فرح محمد رجب الحنجوري (Farah Mohammed Rajab El-Hanjouri) | Developer - Mobile UI | Develops Android application screens using Java and XML, implements citizen and seller interfaces, integrates reservation, availability, and collection workflows, and supports integration tests. |

## 12. Final Deliverables
- Working Android application.
- Complete source code on GitHub.
- Project documentation.
- ERD and database design documentation.
- System architecture diagram.
- Firebase configuration and security rules.
- Cloud Functions source code.
- Test cases and testing report.
- Presentation slides.
- Final project demonstration.

## Team Approval
- نور خالد أحمد أبو زايده — December 23, 2026
- آلاء أحمد محمود الهوبي — December 23, 2026
- فرح محمد رجب الحنجوري — December 23, 2026
- نور محمد كمال قنيطة — December 23, 2026
