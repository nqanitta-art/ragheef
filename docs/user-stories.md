# RAGHEEF: User Stories

Vertex Team. Points are initial suggestions; confirm them with Planning Poker.

## US-01: Account Registration (إنشاء حساب)

**As a** new user
**I want** to create an account as a Citizen, Bakery or Distribution Point
**So that** I can use the features of my role

**Priority:** must-have | **Points:** 5 | **Sprint:** 1 | **Depends on:** TASK-01

### Acceptance Criteria
1. **Given** I am on the registration screen, **When** I submit valid details and choose a role, **Then** my account is created; Bakery and Distribution Point accounts stay pending until activated.
2. **Given** a phone number is already registered, **When** I try to register with it, **Then** I see an error and no second account is created.
3. **Given** required fields are missing or invalid, **When** I submit, **Then** each invalid field shows a clear message.

## US-02: Login and Logout (تسجيل الدخول والخروج)

**As a** registered user
**I want** to log in and out securely
**So that** only I can access my account

**Priority:** must-have | **Points:** 3 | **Sprint:** 1 | **Depends on:** US-01

### Acceptance Criteria
1. **Given** I have an active account, **When** I enter correct credentials, **Then** my home screen opens.
2. **Given** I enter wrong credentials, **When** I press Login, **Then** I see a general error that does not reveal which field is wrong.
3. **Given** I am logged in, **When** I press Logout, **Then** my session ends and protected screens are blocked.

## US-03: Role-Based Access (الصلاحيات حسب الدور)

**As a** registered user
**I want** to see only the screens and actions of my role
**So that** nobody can act outside their permissions

**Priority:** must-have | **Points:** 3 | **Sprint:** 1 | **Depends on:** US-02

### Acceptance Criteria
1. **Given** I am logged in, **When** my home screen loads, **Then** only my role's menu is shown.
2. **Given** I am a Citizen, **When** I call a Bakery or Distribution Point action, **Then** the request is refused.
3. **Given** my Bakery or Point account is pending, **When** I log in, **Then** I see that it awaits activation.

## US-04: Publish Bakery Supply (نشر كمية المخبز)

**As a** Bakery manager
**I want** to publish how much bread I can supply on a date
**So that** distribution points can request from real capacity

**Priority:** must-have | **Points:** 3 | **Sprint:** 2 | **Depends on:** US-03

### Acceptance Criteria
1. **Given** I am logged in as a bakery, **When** I enter a date and a positive quantity, **Then** the supply is shown to distribution points.
2. **Given** I enter zero or a negative number, **When** I save, **Then** I see a validation error.
3. **Given** part of a supply is already approved, **When** I lower it below the approved total, **Then** the change is refused.

## US-05: Send Supply Request (إرسال طلب توريد)

**As a** Distribution Point coordinator
**I want** to request a bread quantity from a bakery
**So that** my point receives enough supply

**Priority:** must-have | **Points:** 5 | **Sprint:** 2 | **Depends on:** US-04

### Acceptance Criteria
1. **Given** a bakery has available supply, **When** I send a request for a quantity within it, **Then** the request is saved as Pending.
2. **Given** I request more than is available, **When** I send, **Then** the request is refused and the available quantity is shown.
3. **Given** I have sent requests, **When** I open my list, **Then** I see each status and approved quantity.

## US-06: Review Supply Request (قبول أو تعديل أو رفض الطلب)

**As a** Bakery manager
**I want** to approve, adjust or reject supply requests
**So that** I commit only to what I can produce

**Priority:** must-have | **Points:** 5 | **Sprint:** 2 | **Depends on:** US-05

### Acceptance Criteria
1. **Given** a request is Pending, **When** I approve it, **Then** it becomes Approved and my available supply decreases.
2. **Given** I can supply only part of it, **When** I change the quantity and approve, **Then** the point sees the adjusted quantity.
3. **Given** I cannot supply it, **When** I reject it, **Then** it becomes Rejected and my supply is unchanged.

## US-07: Open Reservations (فتح الحجز بسقف محدد)

**As a** Distribution Point coordinator
**I want** to open reservations with a total cap and a per-citizen limit
**So that** bookings never exceed confirmed bread

**Priority:** must-have | **Points:** 3 | **Sprint:** 3 | **Depends on:** US-06

### Acceptance Criteria
1. **Given** I have an approved quantity, **When** I set a cap within it, **Then** reservations open for citizens.
2. **Given** I enter a cap above the approved quantity, **When** I save, **Then** it is refused.
3. **Given** reservations are open, **When** I close them, **Then** no new reservations are accepted.

## US-08: Browse Distribution Points (عرض نقاط التوزيع)

**As a** Citizen
**I want** to see distribution points and their remaining bread
**So that** I know where I can reserve

**Priority:** must-have | **Points:** 3 | **Sprint:** 3 | **Depends on:** US-07

### Acceptance Criteria
1. **Given** points have open reservations, **When** I open the list, **Then** I see name, area and remaining loaves.
2. **Given** a point has zero remaining, **When** I view it, **Then** it is marked Sold Out.
3. **Given** there is no connection, **When** I open the list, **Then** I see a clear message and a retry button.

## US-09: Reserve Bread (حجز الخبز)

**As a** Citizen
**I want** to reserve a bread quantity online
**So that** I do not have to wait in a queue to book

**Priority:** must-have | **Points:** 5 | **Sprint:** 3 | **Depends on:** US-08

### Acceptance Criteria
1. **Given** enough bread remains, **When** I reserve within my limit, **Then** the reservation is confirmed and the remaining quantity decreases.
2. **Given** I already have an active reservation in this round, **When** I try again, **Then** it is refused.
3. **Given** I request more than my limit, **When** I confirm, **Then** I see the allowed maximum.

## US-10: Prevent Overbooking (منع تجاوز الكمية)

**As a** Distribution Point coordinator
**I want** bookings to stop automatically when stock runs out
**So that** no citizen is promised bread that does not exist

**Priority:** must-have | **Points:** 3 | **Sprint:** 3 | **Depends on:** US-09

### Acceptance Criteria
1. **Given** two citizens request the last loaves together, **When** both confirm, **Then** only one succeeds.
2. **Given** remaining quantity is zero, **When** a citizen tries to reserve, **Then** the booking is refused.
3. **Given** a request exceeds the remaining quantity, **When** it is sent, **Then** nothing is deducted and the remaining quantity is shown.

## US-11: Unique Reservation Code (رمز حجز فريد)

**As a** Citizen
**I want** a unique code for my confirmed reservation
**So that** I can prove my booking at pickup

**Priority:** must-have | **Points:** 2 | **Sprint:** 4 | **Depends on:** US-09

### Acceptance Criteria
1. **Given** my reservation is confirmed, **When** the confirmation screen opens, **Then** I see a unique code.
2. **Given** many reservations exist, **When** a new code is generated, **Then** it does not match any other code.
3. **Given** a reservation failed, **When** I check my list, **Then** no code was issued.

## US-12: Confirm Pickup (تأكيد الاستلام)

**As a** Distribution Point coordinator
**I want** to verify a code and mark it as redeemed
**So that** bread cannot be collected twice

**Priority:** must-have | **Points:** 5 | **Sprint:** 4 | **Depends on:** US-11

### Acceptance Criteria
1. **Given** a valid code for my point, **When** I confirm pickup, **Then** it is marked Redeemed with the time.
2. **Given** a code was already redeemed, **When** I enter it again, **Then** I see Already Redeemed.
3. **Given** a code is wrong or belongs to another point, **When** I enter it, **Then** it is rejected.

## US-13: Cancel Reservation (إلغاء الحجز)

**As a** Citizen
**I want** to cancel a reservation I cannot collect
**So that** others can use the bread

**Priority:** should-have | **Points:** 3 | **Sprint:** 4 | **Depends on:** US-09

### Acceptance Criteria
1. **Given** my reservation is active and the round is open, **When** I cancel, **Then** the quantity returns to the remaining stock.
2. **Given** it is already redeemed, **When** I try to cancel, **Then** it is refused.
3. **Given** it is cancelled, **When** its code is used, **Then** the code is rejected.

## US-14: Track Reservation Status (متابعة حالة الحجز)

**As a** Citizen
**I want** to see my reservation status and saved code
**So that** I can show it even with a weak connection

**Priority:** should-have | **Points:** 3 | **Sprint:** 4 | **Depends on:** US-11

### Acceptance Criteria
1. **Given** I have reservations, **When** I open My Reservations, **Then** I see Active, Redeemed or Cancelled.
2. **Given** the code was loaded before, **When** I am offline, **Then** I can still see it.
3. **Given** I am offline, **When** the status is shown, **Then** the last update time is shown.

## US-15: Delivery Schedule (موعد التسليم)

**As a** Bakery manager
**I want** to set the delivery time of an approved request
**So that** the point can plan the pickup time

**Priority:** should-have | **Points:** 3 | **Sprint:** 5 | **Depends on:** US-06

### Acceptance Criteria
1. **Given** a request is approved, **When** I set a future time, **Then** the point sees it.
2. **Given** I enter a past time, **When** I save, **Then** it is refused.
3. **Given** the schedule changes, **When** the point opens the request, **Then** the new time is shown.

## US-16: Confirm Batch Receipt (تأكيد استلام الدفعة)

**As a** Distribution Point coordinator
**I want** to record the quantity that actually arrived
**So that** shortages are visible and bookings stay accurate

**Priority:** should-have | **Points:** 3 | **Sprint:** 5 | **Depends on:** US-06, US-07

### Acceptance Criteria
1. **Given** a batch is expected, **When** I enter the received quantity, **Then** it is saved next to the approved quantity.
2. **Given** less arrived than was reserved, **When** I save, **Then** new bookings stop and the shortage is shown.
3. **Given** receipt is already confirmed, **When** I try to confirm again, **Then** it is refused.

## US-17: Notifications (الإشعارات)

**As a** Citizen
**I want** to receive alerts about my booking and schedule changes
**So that** I do not miss my pickup

**Priority:** nice-to-have | **Points:** 5 | **Sprint:** 6 | **Depends on:** US-11, US-15

### Acceptance Criteria
1. **Given** I reserve successfully, **When** the booking is saved, **Then** I receive a confirmation.
2. **Given** the pickup time changes, **When** it is saved, **Then** affected citizens are notified.

## US-18: Reports and Statistics (التقارير والإحصائيات)

**As a** Distribution Point coordinator
**I want** a daily summary of supply, reservations and pickups
**So that** I can follow distribution performance

**Priority:** nice-to-have | **Points:** 5 | **Sprint:** 6 | **Depends on:** US-12

### Acceptance Criteria
1. **Given** there is data for a date, **When** I open the report, **Then** I see received, reserved and redeemed totals.
2. **Given** there is no data, **When** I open it, **Then** I see an empty-state message.

## US-19: Distribution Points Map (خريطة نقاط التوزيع)

**As a** Citizen
**I want** to see nearby points on a map
**So that** I can choose a convenient one

**Priority:** nice-to-have | **Points:** 8 | **Sprint:** 6 | **Depends on:** US-08

### Acceptance Criteria
1. **Given** points have saved locations, **When** I open the map, **Then** they appear as markers.
2. **Given** location permission is denied, **When** I open the map, **Then** I can still browse the list.

## US-20: Export Distribution Log (تصدير سجل التوزيع)

**As a** Distribution Point coordinator
**I want** to export the daily distribution log
**So that** I can keep an external record

**Priority:** nice-to-have | **Points:** 3 | **Sprint:** 6 | **Depends on:** US-12

### Acceptance Criteria
1. **Given** there are pickups for a date, **When** I export, **Then** a CSV file is produced.
2. **Given** I am not authorised for that point, **When** I try to export, **Then** it is refused.

## Definition of Done

- [ ] All acceptance criteria pass
- [ ] Unit/API tests written and passing (project coverage at least 70%)
- [ ] Pull request reviewed by one teammate
- [ ] Merged into main
- [ ] Accepted by the Product Owner
