# Product Backlog & User Stories - RAGHEEF (رغيف)

**Team Name:** Vertex Team  
**Team Members:**
- Noor Mohammed Kamal Qanitta (Product Owner)
- Noor Khaled Ahmed Abu Zaida (Scrum Master)
- Alaa Ahmed Mahmoud Al-Hobi (Developer - Backend & DB)
- Farah Mohammed Rajab El-Hanjouri (Developer - Mobile UI)

## User Types
**1. Citizen (Primary)** - Residents in Gaza seeking daily bread allocations from nearby distribution points, booking quotas, and tracking pickup status.
**2. Distribution Point (Primary)** - Local coordinators managing allocations, requesting bread supply from bakeries, and verifying reservation codes at pickup.
**3. Bakery (Secondary)** - Bread producers publishing available daily supply, reviewing/approving supply requests, and managing delivery schedules.

## Backlog Summary
- Total User Stories: 18
- Must-Have: 12
- Should-Have: 3
- Nice-to-Have: 3

> Points are initial estimates (Fibonacci). The team will confirm them using Planning Poker in Sprint Planning.

---

# Must-Have Stories (Priority 1)

## Story #1: User Registration [5 points] - Sprint 1
**As a** new user (Citizen, Distribution Point, or Bakery)  
**I want to** create an account by selecting my role and entering my details  
**So that** I can access the platform features tailored to my role  

**Labels:** `enhancement`, `must-have`, `sprint-1`, `area: backend`  
**Acceptance Criteria:**
1. Given I am on the registration screen  
   When I select my role and enter valid required details (name, phone/email, password of 8+ chars)  
   Then my account is created and I see a confirmation message  
2. Given I enter a phone number or email that is already registered  
   When I submit the registration form  
   Then I see an error message "Account already exists" and registration is prevented  
3. Given I enter a password with fewer than 8 characters  
   When I submit the form  
   Then I see a validation error and the account is not created  

---

## Story #2: User Login & Role-Based Redirection [3 points] - Sprint 1
**As a** registered user  
**I want to** log in using my credentials  
**So that** I am securely directed to my role-specific dashboard (Citizen, Distribution Point, or Bakery)  

**Labels:** `enhancement`, `must-have`, `sprint-1`, `area: backend`  
**Acceptance Criteria:**
1. Given I am on the login screen  
   When I enter valid credentials  
   Then I am authenticated and redirected to the dashboard matching my assigned role  
2. Given I enter an incorrect password or unregistered identifier  
   When I tap "Login"  
   Then I see an error message "Invalid credentials" and access is denied  
3. Given I am logged in  
   When I tap "Logout"  
   Then my session token is cleared and I am returned to the login screen  

---

## Story #3: Role-Based Access Control (RBAC) [3 points] - Sprint 1
**As a** system administrator  
**I want** platform permissions to be strictly enforced by user role  
**So that** citizens cannot modify stock or approve supply requests, and operators only access their authorized tools  

**Labels:** `enhancement`, `must-have`, `sprint-1`, `area: backend`  
**Acceptance Criteria:**
1. Given I am logged in as a Citizen  
   When I attempt to access Bakery or Distribution Point endpoints/screens  
   Then access is denied (HTTP 403)  
2. Given I am logged in as a Distribution Point coordinator  
   When I manage allocations or verify codes  
   Then I can only modify data belonging to my own distribution point  

---

## Story #4: Publish Daily Available Bakery Supply [5 points] - Sprint 2
**As a** Bakery operator  
**I want to** publish the daily available bread quantity (number of loaves/bundles) and production schedule  
**So that** distribution points know how much bread is available to request  

**Labels:** `enhancement`, `must-have`, `sprint-2`, `area: backend`  
**Acceptance Criteria:**
1. Given I am logged in as a Bakery operator  
   When I enter a valid daily bread supply quantity (> 0) and delivery window and submit  
   Then the available supply is published and visible to distribution points  
2. Given I enter a negative or zero quantity  
   When I try to publish supply  
   Then I see a validation error and the entry is rejected  

---

## Story #5: Send Bread Supply Request to Bakery [5 points] - Sprint 2
**As a** Distribution Point coordinator  
**I want to** send a bread supply request specifying the needed quantity to a bakery  
**So that** I can secure confirmed bread batches for citizens in my area  

**Labels:** `enhancement`, `must-have`, `sprint-2`, `area: frontend`  
**Acceptance Criteria:**
1. Given I am logged in as a Distribution Point coordinator  
   When I select an active bakery, enter the requested quantity, and submit  
   Then a supply request with status "Pending" is created and sent to the bakery  
2. Given the requested quantity exceeds the bakery's published available stock  
   When I try to submit the request  
   Then I see a warning message and cannot submit beyond available supply  

---

## Story #6: Review, Approve, Adjust, or Reject Supply Requests [5 points] - Sprint 2
**As a** Bakery operator  
**I want to** review incoming supply requests and approve, adjust the quantity, or reject them  
**So that** bakery output aligns realistically with actual distribution-point demand  

**Labels:** `enhancement`, `must-have`, `sprint-2`, `area: backend`  
**Acceptance Criteria:**
1. Given I have a "Pending" supply request from a distribution point  
   When I approve the request (or approve with an adjusted quantity)  
   Then the request status updates to "Approved", my remaining bakery stock decreases accordingly, and the distribution point's confirmed cap is updated  
2. Given I reject a supply request with a reason  
   When I confirm rejection  
   Then the request status updates to "Rejected" and no stock is deducted  

---

## Story #7: Set Confirmed Reservation Cap at Distribution Point [3 points] - Sprint 2
**As a** Distribution Point coordinator  
**I want** my maximum reservable bread quota to match the confirmed supply approved by the bakery  
**So that** citizens can only book bread that is genuinely available  

**Labels:** `enhancement`, `must-have`, `sprint-2`, `area: backend`  
**Acceptance Criteria:**
1. Given a bakery approves a supply batch of 500 bundles for my distribution point  
   When the batch is confirmed for the day  
   Then my distribution point's active available quota becomes 500 bundles  
2. Given I have no confirmed supply for the day  
   When citizens view my distribution point  
   Then the available quantity displays as 0 and booking is disabled  

---

## Story #8: Browse Distribution Points & Real-Time Remaining Quantities [5 points] - Sprint 3
**As a** Citizen  
**I want to** view nearby distribution points along with their real-time remaining bread quantities and status  
**So that** I can choose an available point without waiting in uncertain physical queues  

**Labels:** `enhancement`, `must-have`, `sprint-3`, `area: frontend`  
**Acceptance Criteria:**
1. Given I am logged in as a Citizen  
   When I open the distribution points list  
   Then I see each point's name, location, pickup window, remaining quantity, and availability status ("Available" / "Out of Stock")  
2. Given a distribution point's stock changes  
   When I refresh or view the list  
   Then the updated remaining quantity is displayed accurately  

---

## Story #9: Online Bread Quota Reservation [8 points] - Sprint 3
**As a** Citizen  
**I want to** select an available distribution point and reserve my required bread quota online  
**So that** my daily bread share is guaranteed before I arrive at the point  

**Labels:** `enhancement`, `must-have`, `sprint-3`, `area: backend`  
**Acceptance Criteria:**
1. Given a distribution point has sufficient remaining stock and I have no active duplicate booking for the same cycle  
   When I select my allowed bread quantity and confirm booking  
   Then my reservation is saved with status "Confirmed" and the point's remaining stock decreases atomically  
2. Given I already have an active reservation for the current distribution cycle  
   When I try to create another reservation  
   Then the system prevents duplicate booking and displays "You already have an active reservation"  

---

## Story #10: Smart Quantity Locking & Auto-Stop at Zero [8 points] - Sprint 3
**As a** Distribution Point coordinator  
**I want** the system to lock quantities during booking and automatically close reservations when remaining stock hits zero  
**So that** overbooking never occurs even during peak concurrent requests  

**Labels:** `enhancement`, `must-have`, `sprint-3`, `area: backend`  
**Acceptance Criteria:**
1. Given only 1 bread quota remains and two citizens submit bookings simultaneously  
   When the requests are processed inside an atomic transaction  
   Then only one booking succeeds and the second receives "Sorry, stock just ran out"  
2. Given the remaining bread quantity reaches 0  
   When any citizen views that distribution point  
   Then the status automatically switches to "Fully Booked / Out of Stock" and the "Reserve" button is disabled  

---

## Story #11: Unique Reservation Code Generation [3 points] - Sprint 3
**As a** Citizen  
**I want to** receive a unique reservation code immediately after my booking is confirmed  
**So that** I have a clear digital reference to present at pickup  

**Labels:** `enhancement`, `must-have`, `sprint-3`, `area: backend`  
**Acceptance Criteria:**
1. Given my bread reservation is confirmed  
   When the confirmation screen loads  
   Then a unique alphanumeric reservation code (and/or QR code) is displayed along with point name, quantity, and pickup time  
2. Given I navigate to "My Reservations" later  
   When I view my active booking  
   Then the same unique reservation code and status ("Confirmed") remain accessible  

---

## Story #12: Verify Reservation Code & Confirm Pickup (Prevent Double Claims) [5 points] - Sprint 4
**As a** Distribution Point coordinator  
**I want to** enter or scan a citizen's unique reservation code at pickup and mark it as redeemed  
**So that** each reservation is collected only once and duplicate claims are blocked  

**Labels:** `enhancement`, `must-have`, `sprint-4`, `area: frontend`  
**Acceptance Criteria:**
1. Given a citizen presents a valid "Confirmed" reservation code  
   When I verify the code and tap "Confirm Pickup"  
   Then the reservation status changes to "Redeemed" with a timestamp and a success message is shown  
2. Given a code has already been marked as "Redeemed"  
   When the same code is entered again  
   Then the system displays an alert "Code already redeemed" and blocks duplicate pickup  
3. Given an invalid or non-existent code is entered  
   When I tap "Verify"  
   Then the system displays "Invalid reservation code"  

---

# Should-Have Stories (Priority 2)

## Story #13: Track Reservation & Pickup Status History [3 points] - Sprint 4
**As a** Citizen  
**I want to** view my current and past reservations with their statuses (Confirmed, Redeemed, Cancelled, Expired)  
**So that** I can track my pickup history clearly  

**Labels:** `enhancement`, `should-have`, `sprint-4`, `area: frontend`  
**Acceptance Criteria:**
1. Given I am logged in as a Citizen  
   When I open "My Reservations"  
   Then I see my active booking at the top and a chronological list of previous reservations with dates, quantities, and statuses  

---

## Story #14: Cancel Reservation & Release Quota Back to Stock [3 points] - Sprint 4
**As a** Citizen  
**I want to** cancel my active reservation before pickup cutoff time  
**So that** my unused bread quota is automatically returned to the distribution point's available stock for others  

**Labels:** `enhancement`, `should-have`, `sprint-4`, `area: backend`  
**Acceptance Criteria:**
1. Given I have an active "Confirmed" reservation before the pickup cutoff time  
   When I tap "Cancel Reservation" and confirm  
   Then the reservation status becomes "Cancelled" and the reserved quantity is added back to the distribution point's available stock  
2. Given my reservation is already "Redeemed"  
   When I view the reservation  
   Then the cancel option is hidden/disabled  

---

## Story #15: Instant Notifications for Booking & Supply Updates [5 points] - Sprint 4
**As a** user (Citizen or Distribution Point coordinator)  
**I want to** receive notifications when my reservation is confirmed/redeemed or when a supply request is approved/updated  
**So that** I stay informed of schedule or status changes in real time  

**Labels:** `enhancement`, `should-have`, `sprint-4`, `area: backend`  
**Acceptance Criteria:**
1. Given a bakery approves or adjusts a distribution point's supply request  
   When the status updates  
   Then the distribution point coordinator receives an in-app/push alert with the updated details  
2. Given a citizen's reservation status changes (Confirmed, Redeemed, or Schedule Updated)  
   When the event occurs  
   Then the citizen receives a clear notification message  

---

# Nice-to-Have Stories (Priority 3)

## Story #16: Distribution Point & Bakery Daily Summary Statistics [5 points] - Sprint 5
**As a** Distribution Point coordinator or Bakery operator  
**I want to** view daily summary statistics (total supplied, reserved, redeemed, and remaining loaves)  
**So that** I can evaluate daily distribution efficiency and plan future batches  

**Labels:** `enhancement`, `nice-to-have`, `sprint-5`, `area: frontend`  
**Acceptance Criteria:**
1. Given I am logged in as a Bakery or Distribution Point operator  
   When I open the "Daily Summary" screen  
   Then I see accurate totals for confirmed supply, active reservations, completed pickups, and remaining stock  

---

## Story #17: Interactive Map View of Distribution Points [5 points] - Sprint 5
**As a** Citizen  
**I want to** view nearby distribution points on a simple map with availability pins  
**So that** I can easily locate the closest point with available bread  

**Labels:** `enhancement`, `nice-to-have`, `sprint-5`, `area: frontend`  
**Acceptance Criteria:**
1. Given I am on the distribution points screen  
   When I switch to "Map View"  
   Then I see pins for active distribution points indicating whether bread is available or out of stock  

---

## Story #18: Export Daily Distribution Log [3 points] - Sprint 6
**As a** Distribution Point coordinator  
**I want to** export the daily list of confirmed and redeemed reservations (CSV/PDF)  
**So that** I can keep an offline backup record in case of connectivity drops  

**Labels:** `enhancement`, `nice-to-have`, `sprint-6`, `area: backend`  
**Acceptance Criteria:**
1. Given I am on the daily operations screen  
   When I tap "Export Daily Log"  
   Then a downloadable summary file containing reservation codes, quantities, and pickup statuses is generated  

---

## Icebox (Future Considerations)
- SMS fallback reservation codes for users without mobile internet access
- Multi-language Arabic/English toggle across all screens
- Automated demand forecasting based on neighborhood population data
