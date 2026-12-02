Let’s treat this like a real **Low-Level Design (LLD) interview**. I’ll act as your interviewer and give you a comprehensive **Parking Lot** problem statement with rich, clear requirements so that as you design it—and when you come back later to revise—every piece connects cleanly.

---

### Interview Problem: Multi-Floor Smart Parking Lot System

> *"Welcome! Today I want you to design the **Low-Level Design** for a **Multi-Floor Smart Parking Lot System** for a commercial mall. Take your time structuring your classes, relationships, patterns, and edge cases—we’ll review your design once you share it."*

---

### 1. Functional Requirements

* **Multi-Floor & Multi-Gate Structure:**
* The parking lot has multiple floors (`Floor 1`, `Floor 2`, etc.), and each floor contains multiple parking spots (`Spot 1`, `Spot 2`, ...).
* There are multiple **Entry Gates** and **Exit Gates**.


* **Vehicle Types & Spot Compatibility:**
* Support at least three vehicle categories: `MOTORCYCLE`, `CAR` (includes sedans/SUVs), and `TRUCK` (or `LARGE_VEHICLE`).
* Parking spots come in matching sizes/types (`SMALL` / `MOTORCYCLE`, `COMPACT` / `MEDIUM` / `CAR`, `LARGE` / `TRUCK`).
* Define clear compatibility rules (for example: a `MOTORCYCLE` can fit in a `SMALL`, `MEDIUM`, or `LARGE` spot if needed, a `CAR` needs at least `MEDIUM` or `LARGE`, and a `TRUCK` requires `LARGE`).


* **Spot Allocation Strategy:**
* When a vehicle arrives at an entry gate, the system finds an available compatible spot (e.g., nearest to the gate, or lowest floor/spot number).
* If no compatible spot is available, deny entry gracefully (e.g., `"Parking Lot Full"` for that vehicle type).


* **Ticketing & Exit Flow:**
* On entry, issue a **Parking Ticket** containing `ticketId`, `vehicle`, `spot`, `entryTime`, and `status` (`ACTIVE` / `PAID`).
* On exit, scan/look up the ticket, record `exitTime`, calculate the **parking fee**, process **payment**, free up the parking spot, and mark the ticket settled.


* **Pricing / Fee Calculation:**
* Support flexible pricing rules (for example: hourly rates that vary by vehicle type, a minimum charge, or peak vs. off-peak / flat + hourly).


* **Payment Modes:**
* Support multiple payment methods at exit (e.g., `CASH`, `CARD`, `UPI`) and handle payment failure cleanly without prematurely releasing the spot before payment succeeds.


* **Real-Time Availability / Display Board:**
* Ability to check or display available spot counts per floor and/or per spot type at any moment.



---

### 2. Non-Functional & Edge-Case Expectations to Keep in Mind

* **Thread Safety / Concurrency:** Two vehicles arriving at different entry gates at the same time shouldn't be assigned the same parking spot.
* **Extensibility & SOLID Principles:** Adding a new vehicle type (`EV_CAR`), a new pricing rule (`WEEKEND_SURGE`), or a new payment method shouldn't require rewriting core orchestration classes.
* **Edge Cases to Think Through:**
* Invalid or already-closed ticket presented at exit.
* Vehicle exits in less than 1 hour (rounding/minimum billing rule).
* Spot becomes occupied/unoccupied cleanly across repeated check-ins and check-outs.



---

### 3. Suggested Checklist to Connect All Dots During Design & Revision

When you write your solution, make sure you explicitly cover:

1. **Entities & Models:** `ParkingLot`, `ParkingFloor`, `ParkingSpot` (and subclasses/types), `Vehicle` (and subclasses/types), `ParkingTicket`, `EntryGate`, `ExitGate`.
2. **Design Patterns Used (and Why):** Where you use **Strategy** (spot allocation, pricing, payment), **Factory** (creating spots/vehicles/payments if applicable), or **Singleton** (if the parking lot / manager is a single instance—be ready to justify thread safety and testability!).
3. **Class Relationships & Key Methods:** Clear fields, method signatures, and how `parkVehicle()` and `unparkVehicle()` interact.
4. **Concurrency & Edge Cases:** Where locks/`synchronized`/atomic operations live and what happens on failure.

---
### Simple Rule of Thumb

* **Concrete class:** *"I need a real object with data and working code right now."*
* **Abstract class:** *"These closely related classes share data/code, and I want to avoid repeating it."*
* **Interface:** *"I want a plug-and-play contract that different classes can implement in their own way."*

Do you want to look at a specific class from the parking lot design and test whether changing it to an interface or abstract class would help or hurt?


---
# Question Formats
Welcome to your Low-Level Design interview! Today, we are going to design an **Enterprise-Grade Multi-Floor Smart Parking Lot System**—including modern **Electric Vehicle (EV) charging** capabilities.

Because this is a comprehensive problem you want to solve on your own and keep as a master revision guide, I am laying out **all possible functional variations, edge cases, and architectural topics** you might encounter in a real interview.

Treat this prompt like a real interview workspace: **clarify your assumptions (pick which options you want to implement first), map out your entities, identify your design patterns, and write your code.**

---

### The Interview Prompt: Smart Multi-Floor Parking Lot (with EV Support)

> *"Design the Low-Level Design (LLD) for a multi-floor, multi-gate smart parking lot system for a modern tech park/mall. It must handle traditional vehicles, electric vehicles requiring charging, dynamic spot allocation, flexible pricing, multiple payment methods, live display boards, and high concurrency."*

---

### 1. Core Domain & Vehicle/Spot Options (Including EVs)

* **Physical Layout:**
* Multiple floors (`Floor 1`, `Floor 2`, ..., `Floor N`), each containing a configurable mix of parking spots.
* Multiple **Entry Gates** and **Exit Gates** (and optionally **Floor-level / Central Display Boards**).


* **Vehicle Categories to Support:**
* `MOTORCYCLE` (2-wheelers)
* `CAR` (Hatchbacks, Sedans, SUVs)
* `TRUCK` / `BUS` (Heavy/Large vehicles)
* **EV Scenario (`ELECTRIC_CAR` / `ELECTRIC_BIKE`):** Electric vehicles that either:
* **Option A (Dedicated EV Spots):** Park only in `EV_SPOT`s equipped with a charging panel, OR
* **Option B (Hybrid/Fallback):** Prefer an `EV_SPOT` if they request charging, or fall back to a regular compatible spot (`MEDIUM`/`LARGE`) if they only need parking (or if EV spots are full).




* **Spot Types & Compatibility Rules:**
* `SMALL` (Motorcycles)
* `MEDIUM` / `COMPACT` (Cars, Motorcycles)
* `LARGE` (Trucks, Cars, Motorcycles)
* `EV_SPOT` (Equipped with a `Charger`—e.g., `SLOW_AC` vs. `FAST_DC`, or metered kWh usage)
* `HANDICAPPED` *(Bonus variation: reserved spots with permit validation)*



---

### 2. Spot Allocation Options (Strategy Pattern)

When a vehicle arrives at an Entry Gate, how does the system choose a spot? Support pluggable strategies:

* **Option A — Nearest to Entry Gate:** Assigns the closest available compatible spot relative to the specific `EntryGate` the vehicle entered from.
* **Option B — Lowest Floor First:** Fills Floor 1 completely before routing vehicles to Floor 2.
* **Option C — Best-Fit / Exact-Size First:** Matches `MOTORCYCLE -> SMALL` first before spilling over into `MEDIUM` or `LARGE` so large spots aren't wasted on bikes.
* **Option D — EV Charging Preference:** Routes EVs requesting charging to spots with an active/working charger first.

---

### 3. EV Charging & Metering Options (Decorator / Composition / Strategy)

How should EV charging integrate into the parking lifecycle?

* **Charging Capability:** An `EVSpot` has a charger (`Charger` interface or component) that tracks whether the vehicle opted into charging upon entry.
* **Billing Models for EVs:**
* **Option A — Flat EV Add-on Fee:** Parking fee + fixed charging surcharge.
* **Option B — Metered Consumption (kWh) + Time:** Parking fee (per hour) + `(unitsConsumedInKWh * ratePerKWh)`.
* **Option C — Idle/Overstay Penalty:** Extra charge if the EV stays plugged in after reaching 100% battery.



---

### 4. Ticketing, Pricing & Payment Options

* **Entry & Ticket Issuance:**
* Generates a `ParkingTicket` with `ticketId`, `vehicle`, `assignedSpot`, `entryGateId`, `entryTime`, `isChargingEnabled`, and `TicketStatus` (`ACTIVE`, `PAID`, `LOST`).
* **Rejection Scenarios:** Gracefully rejects entry if the lot is full for that vehicle type, if the vehicle is already parked (duplicate active license plate), or if the spot/charger is under `MAINTENANCE`.


* **Pricing Rules (`PricingStrategy`):**
* **Option A — Hourly Rate by Vehicle Type:** Rounded up to the nearest hour (e.g., 1 hr 10 mins = 2 hours), with a minimum 1-hour charge.
* **Option B — Slab-Based / Tiered Pricing:** First 2 hours flat ₹50, every subsequent hour ₹30.
* **Option C — Weekend / Peak-Hour Surge Pricing:** Multiplier applied during peak hours or weekends.
* **Option D — Combined Parking + EV Charging Bill:** Using **Decorator** or **Composite Pricing** to combine base parking fee + EV energy charges + taxes.


* **Exit & Payment Processing (`PaymentStrategy`):**
* Scan ticket → calculate total amount → process payment (`UPI`, `CREDIT_CARD`, `CASH`, `FASTAG / WALLET`).
* **Failure Handling:** If payment fails or times out, the exit barrier stays closed, the ticket remains `ACTIVE`, and the spot is **not** marked free.
* **Lost Ticket Scenario:** Flat penalty fee + vehicle verification before exit.



---

### 5. Real-Time Display & Notifications (Observer Pattern)

* **Floor & Entrance Display Boards:** Automatically update available counts per spot type (`SMALL`, `MEDIUM`, `LARGE`, `EV_SPOT`) whenever a vehicle parks, unparks, or a spot goes into maintenance—without tight coupling inside `ParkingSpot`.
* **Lot Full Alert:** Main entrance board displays `"LOT FULL"` when total available capacity hits zero.

---

### 6. Admin & Operational Controls

* Dynamically **add/remove floors** or **add/remove parking spots**.
* Mark a specific spot or EV charger as **`OUT_OF_SERVICE` / `MAINTENANCE**` (so the allocation strategy skips it) and restore it later.
* Query currently parked vehicles by `licensePlate` or `ticketId`.

---

### 7. Concurrency, Thread Safety & Edge Cases (Interview Deep-Dive Topics)

Be ready to defend how your code handles:

1. **Race Conditions at Multiple Entry Gates:** Two cars arrive at `Gate-1` and `Gate-2` at the exact same millisecond when only 1 `MEDIUM` spot is left. How do you guarantee only one gets it without locking the entire building unnecessarily? *(e.g., per-floor/per-spot-type locks, `ReentrantLock`, or `ConcurrentHashMap` + atomic spot reservation).*
2. **Double Exit / Replay Attack:** Scanning the same `ticketId` twice at two exit gates simultaneously.
3. **Duplicate Entry:** A vehicle with license plate `KA-01-HH-1234` already has an `ACTIVE` ticket and tries to enter again.
4. **Extensibility (SOLID Principles):** How easily can we add a `HYDROGEN_CAR`, a `VIP_SPOT`, or a `CRYPTO_PAYMENT` tomorrow without modifying existing classes?

---

### Your Turn, Candidate!

To structure this just like a real 45–60 minute LLD interview, walk me through your solution step by step:

1. **Scope & Assumptions:** Which EV, Pricing, and Allocation options from above are you choosing for your v1 design?
2. **Core Entities & Relationships:** List your classes, **abstract classes**, **interfaces**, and **enums** (and explain *why* each is an interface vs. abstract class).
3. **Design Patterns Mapping:** Which patterns are you applying and where?
4. **Implementation & Concurrency:** Write out your classes and key methods (`parkVehicle`, `unparkVehicle`, EV charging calculation, thread safety).

Whenever you're ready, share your first part (or your full design), and I’ll review it like your interviewer!