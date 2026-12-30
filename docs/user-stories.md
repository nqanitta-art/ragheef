# RAGHEEF: User Stories

**Team Name:** Vertex Team  
**Note:** Story points are initial suggestions; confirm them with Planning Poker.

---

## US-01: User Registration (إنشاء حساب)

**As a** new user  
**I want to** create an account as a Citizen or a Seller (associated with a bakery or distribution point)  
**So that** I can access the application features related to my role.

**Priority:** must-have | **Points:** 5 | **Sprint:** 1 | **Depends on:** TASK-01

### Acceptance Criteria
1. **Given** I am on the registration screen, **When** I enter valid details and select the Citizen role (including my family size), **Then** my account is created successfully.
2. **Given** I am on the registration screen, **When** I select the Seller role and link my account to a bakery or distribution point, **Then** my account is created with Seller permissions.
3. **Given** required fields are missing or invalid, **When** I submit the form, **Then** each invalid field displays a clear error message and no account is created.
4. **Given** an email or phone number is already registered, **When** I try to register with it, **Then** I see an error message preventing duplicate accounts.

---

## US-02: Login and Logout (تسجيل الدخول والخروج)

**As a** registered user  
**I want to** log in and log out securely  
**So that** only I can access my personal account and protected screens.

**Priority:** must-have | **Points:** 3 | **Sprint:** 1 | **Depends on:** US-01

### Acceptance Criteria
1. **Given** I have a registered account, **When** I enter correct credentials, **Then** I am authenticated and redirected to my role's home screen.
2. **Given** I enter wrong credentials, **When** I tap Login, **Then** I see a general error message that does not reveal which field is incorrect.
3. **Given** I am logged in, **When** I tap Logout, **Then** my session ends and protected screens cannot be accessed without logging in again.

---

## US-03: Role-Based Access Control (الصلاحيات حسب الدور)

**As a** registered user  
**I want to** see only the screens and actions permitted for my role  
**So that** citizens and sellers cannot access unauthorized data or operations.

**Priority:** must-have | **Points:** 3 | **Sprint:** 1 | **Depends on:** US-02

### Acceptance Criteria
1. **Given** I am logged in as a Citizen, **When** my home screen loads, **Then** I only see citizen features and can only view my own reservations.
2. **Given** I am logged in as a Seller, **When** I view reservations, **Then** I can only access reservations belonging to my authorized bakery or distribution point.
3. **Given** a Citizen attempts to perform a Seller action (or access another citizen's reservation), **When** the request is sent, **Then** it is rejected by security rules.

---

## US-04: Citizen Profile & Family Size (ملف المواطن وعدد أفراد الأسرة)

**As a** Citizen  
**I want to** view my registered profile and family size  
**So that** the system calculates my accurate daily bread quota.

**Priority:** must-have | **Points:** 2 | **Sprint:** 2 | **Depends on:** US-03

### Acceptance Criteria
1. **Given** I am logged in as a Citizen, **When** I open my profile, **Then** I see my name, contact info, registered family size, and permitted daily quota (1 bundle for 1–5 members, 2 bundles for >5 members).
2. **Given** I try to manually change my family size without verification, **When** I attempt to save, **Then** the change is restricted to protect quota fairness.

---

## US-05: Seller Location Profile & Crowd Status (إدارة بيانات الموقع وحالة الازدحام)

**As a** Seller  
**I want to** manage my bakery or distribution point details and update the crowd status  
**So that** citizens have accurate location and crowding information before visiting.

**Priority:** must-have | **Points:** 3 | **Sprint:** 2 | **Depends on:** US-03

### Acceptance Criteria
1. **Given** I am logged in as a Seller, **When** I update my location name, address, or image, **Then** the updated details are saved and displayed to citizens.
2. **Given** I am managing my location, **When** I set the crowd status to Low, Medium, or High, **Then** citizens see the updated crowd status separately from stock status.

---

## US-06: Record Allocations & Received Quantities (تسجيل التخصيصات والكميات المستلمة)

**As a** Seller  
**I want to** record approved bread allocations and confirm the quantities actually received at my location  
**So that** my available stock reflects real bread supply.

**Priority:** must-have | **Points:** 5 | **Sprint:** 3 | **Depends on:** US-05

### Acceptance Criteria
1. **Given** I am logged in as a Seller, **When** I record an approved allocation and actual received quantity (positive numbers), **Then** both values are saved and available stock updates accordingly.
2. **Given** I enter zero or a negative number, **When** I save, **Then** the system rejects it with a clear validation error.
3. **Given** stock is already reserved, **When** I view my stock dashboard, **Then** I see allocated, received, reserved, available, and delivered quantities separately.

---

## US-07: Browse Bread Availability & Locations (عرض المواقع والكميات المتاحة)

**As a** Citizen  
**I want to** browse participating bakeries and distribution points and check their available bread  
**So that** I can choose a suitable location before travelling.

**Priority:** must-have | **Points:** 3 | **Sprint:** 3 | **Depends on:** US-06

### Acceptance Criteria
1. **Given** locations have recorded stock, **When** I open the locations list, **Then** I see each location's name, address, available quantity, stock status (Available / Limited Quantity / Sold Out), crowd status (Low / Medium / High), and latest update time.
2. **Given** a location has zero available bundles, **When** I view it, **Then** its status is clearly marked Sold Out and new reservations are disabled.
3. **Given** there is no internet connection, **When** I open the list, **Then** I see locally cached data along with the latest update time.

---

## US-08: Family-Based Daily Reservation (حجز الحصة اليومية حسب عدد أفراد الأسرة)

**As a** Citizen  
**I want to** reserve my family's daily bread quota from one selected location  
**So that** I can secure my bread online without waiting in long queues.

**Priority:** must-have | **Points:** 5 | **Sprint:** 4 | **Depends on:** US-04, US-07

### Acceptance Criteria
1. **Given** my family has 1–5 members and has not reserved today, **When** I reserve at a location with available stock, **Then** I can reserve 1 bundle and my status updates to CONFIRMED.
2. **Given** my family has more than 5 members and has not reserved today, **When** I reserve at a location with available stock, **Then** I can reserve up to 2 bundles daily.
3. **Given** my family has already completed its daily quota, **When** I try to reserve again on the same day (even at another location), **Then** the reservation is rejected automatically.
4. **Given** I am offline, **When** I try to create a new reservation, **Then** the action is disabled because cloud validation is required.

---

## US-09: Atomic Stock Deduction & Overbooking Prevention (خصم المخزون ومنع تجاوز الكمية)

**As a** Seller  
**I want** available stock to decrease atomically with each confirmed reservation and stop when stock runs out  
**So that** bookings never exceed the actual available bread.

**Priority:** must-have | **Points:** 5 | **Sprint:** 4 | **Depends on:** US-08

### Acceptance Criteria
1. **Given** two citizens try to reserve the last available bundle simultaneously, **When** both confirm, **Then** only one reservation succeeds via atomic server transaction and the other is refused.
2. **Given** a reservation is confirmed for 2 bundles out of 100 available, **When** the transaction completes, **Then** the remaining stock immediately updates to 98.
3. **Given** remaining stock is zero, **When** a citizen tries to reserve, **Then** the booking is refused and nothing is deducted.

---

## US-10: Unique Reservation Code Generation (توليد رمز حجز فريد)

**As a** Citizen  
**I want to** receive a unique reservation code immediately after my reservation is confirmed  
**So that** I can present it to collect my bread.

**Priority:** must-have | **Points:** 2 | **Sprint:** 4 | **Depends on:** US-08

### Acceptance Criteria
1. **Given** my reservation is confirmed, **When** the confirmation screen opens, **Then** a unique code (e.g., `RG-8K42P9`) is generated and displayed.
2. **Given** a reservation fails validation, **When** I return to my list, **Then** no reservation code is issued.

---

## US-11: View Active Reservations Dashboard (لوحة الحجوزات النشطة للبائع)

**As a** Seller  
**I want to** view active reservations for my location  
**So that** I can organize daily bread handovers.

**Priority:** should-have | **Points:** 3 | **Sprint:** 4 | **Depends on:** US-10

### Acceptance Criteria
1. **Given** citizens have confirmed reservations at my location, **When** I open my active reservations list, **Then** I see each reservation code, citizen verification info, reserved quantity, date, and status.
2. **Given** a reservation is cancelled or delivered, **When** I refresh the active list, **Then** it is removed from the active list while remaining in historical records.

---

## US-12: Cancel Reservation (إلغاء الحجز قبل الموعد النهائي)

**As a** Citizen  
**I want to** cancel my confirmed reservation before the collection deadline  
**So that** the uncollected bread returns to available stock for others.

**Priority:** must-have | **Points:** 3 | **Sprint:** 5 | **Depends on:** US-08

### Acceptance Criteria
1. **Given** my reservation is CONFIRMED and the collection deadline has not passed, **When** I cancel it, **Then** its status changes to CANCELLED, the quantity returns to available stock, and it disappears from the seller's active list.
2. **Given** I cancelled my reservation, **When** I try to make another reservation on the same day, **Then** it is refused because the family's daily quota is not restored after cancellation.
3. **Given** a reservation is already DELIVERED or EXPIRED, **When** I try to cancel it, **Then** the cancellation is rejected.

---

## US-13: Verify Code & Confirm Handover (التحقق من الرمز وتأكيد التسليم)

**As a** Seller  
**I want to** verify a citizen's unique reservation code and confirm bread collection  
**So that** each reservation is collected only once by the authorized holder.

**Priority:** must-have | **Points:** 5 | **Sprint:** 5 | **Depends on:** US-10, US-11

### Acceptance Criteria
1. **Given** a valid CONFIRMED code belonging to my location, **When** I confirm handover, **Then** the status changes to DELIVERED and delivered stock increases.
2. **Given** a code is already DELIVERED, **When** I enter it again, **Then** the system rejects it to prevent duplicate collection.
3. **Given** a code is CANCELLED, EXPIRED, invalid, or belongs to another location, **When** I enter it, **Then** collection is rejected.
4. **Given** I am offline, **When** I try to confirm handover, **Then** the action is disabled because cloud validation is required.

---

## US-14: Track Reservation Status & Offline Viewing (متابعة حالة الحجز والعرض بدون إنترنت)

**As a** Citizen  
**I want to** view my reservation history, status, and saved code even when offline  
**So that** I can track my reservations and show my code despite weak connectivity.

**Priority:** should-have | **Points:** 3 | **Sprint:** 5 | **Depends on:** US-10, US-12, US-13

### Acceptance Criteria
1. **Given** I have reservations, **When** I open My Reservations, **Then** I see each reservation's status (`CONFIRMED`, `CANCELLED`, `EXPIRED`, or `DELIVERED`) and code.
2. **Given** my reservation was loaded previously, **When** I am offline, **Then** I can still view the cached reservation code and its last update time.

---

## US-15: Reservation Expiration Handling (معالجة انتهاء صلاحية الحجز)

**As a** Seller  
**I want** reservations whose collection deadline has passed to be marked EXPIRED  
**So that** expired codes cannot be used to collect bread later.

**Priority:** should-have | **Points:** 3 | **Sprint:** 5 | **Depends on:** US-13

### Acceptance Criteria
1. **Given** a CONFIRMED reservation passes its collection deadline without handover, **When** the deadline expires, **Then** its status updates to EXPIRED.
2. **Given** a reservation is EXPIRED, **When** a seller enters its code, **Then** collection is refused.

---

## US-16: Push Notifications (الإشعارات)

**As a** user (Citizen or Seller)  
**I want to** receive notifications about important reservation updates and cancellations  
**So that** I stay informed promptly without manually checking the app.

**Priority:** nice-to-have | **Points:** 5 | **Sprint:** 6 | **Depends on:** US-12, US-13

### Acceptance Criteria
1. **Given** a citizen confirms a reservation, **When** the transaction succeeds, **Then** the citizen receives a confirmation notification.
2. **Given** a citizen cancels a reservation, **When** the cancellation is saved, **Then** the assigned seller receives a cancellation notification (while Firestore remains updated even if FCM fails).

---

## US-17: Basic Reports & Statistics (التقارير والإحصائيات الأساسية)

**As a** Seller  
**I want to** view basic reports about my daily bread distribution  
**So that** I can track allocated, received, reserved, delivered, and remaining quantities.

**Priority:** nice-to-have | **Points:** 5 | **Sprint:** 6 | **Depends on:** US-06, US-13

### Acceptance Criteria
1. **Given** there is distribution data for a date, **When** I open Reports, **Then** I see totals for allocated, received, reserved, cancelled, delivered, and remaining bundles.
2. **Given** there is no data for a selected date, **When** I open Reports, **Then** I see a clear empty-state message.

---

## US-18: Interactive Map (الخريطة التفاعلية)

**As a** Citizen  
**I want to** view participating bakeries and distribution points on an interactive map  
**So that** I can easily identify nearby locations.

**Priority:** nice-to-have | **Points:** 8 | **Sprint:** 6 | **Depends on:** US-07

### Acceptance Criteria
1. **Given** locations have saved coordinates, **When** I open the map, **Then** they appear as markers displaying location info and stock status.
2. **Given** location permission is denied, **When** I open the map, **Then** I can still browse locations in the standard list view.

---

## Definition of Done

- [ ] All acceptance criteria pass
- [ ] Unit / Firebase Emulator tests written and passing (project coverage at least 70%)
- [ ] Code follows team standards and is properly documented
- [ ] Pull request reviewed by at least one teammate
- [ ] Merged into `main` branch
- [ ] Accepted by the Product Owner
