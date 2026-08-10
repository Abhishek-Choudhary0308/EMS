# Employee Management System (EMS) — Phase 1 (Core Java)

Console-based, menu-driven EMS built from the BRS (EMS_BRS_Final_v1_0),
using only Core Java: Scanner for input, arrays for storage, OOP,
exceptions — no Collections, File I/O, DB, or GUI.

## How to compile & run

```bash
cd src
javac -d ../bin com/technova/ems/**/*.java com/technova/ems/*.java
# or, from the project root:
find src -name "*.java" > sources.txt && javac -d bin @sources.txt

java -cp bin com.technova.ems.Main
```

Default login credentials (Section 5 / FR-002):
- `admin` / `admin123`
- `hrmanager` / `hr@123`

## Package structure (modules)

```
com.technova.ems
├── Main.java                 Entry point — Welcome → Login → Dashboard loop
│
├── model/                    Business entities & master data
│   ├── Employee.java         Abstract base class (encapsulation, abstraction)
│   ├── Developer.java        }
│   ├── Tester.java           } concrete subclasses — inheritance +
│   ├── HRExecutive.java      } polymorphic dailyWork() (FR-010)
│   ├── Manager.java          }
│   ├── User.java             Authenticated user
│   ├── Department.java       Department Master (Section 8.1)
│   ├── EmployeeCategory.java Employee Type Master (Section 8.2)
│   ├── Gender.java / EmploymentStatus.java / SearchCriteria.java
│
├── exception/                Custom checked exceptions (Section 10)
│   ├── EMSException.java
│   ├── EmployeeNotFoundException.java
│   ├── DuplicateEmployeeException.java
│   ├── StorageFullException.java
│   └── InvalidInputException.java
│
├── service/                  Business logic (no console I/O here)
│   ├── AuthService.java      Login, attempt tracking, logout (FR-001–004)
│   ├── EmployeeService.java  Array-based CRUD (FR-005–010)
│   ├── EmployeeFactory.java  Overloaded factory methods → correct subclass
│   └── ReportService.java    Reports (FR-011)
│
├── util/                     Reusable helpers
│   ├── ConsoleReader.java    Scanner wrapper with retry-until-valid prompts
│   ├── InputValidator.java   Regex/range validation rules (Section 9)
│   └── IdGenerator.java      Static counter → sequential Employee IDs
│
├── concurrency/               Multithreading Demo module (see below)
│
└── ui/                       Menu-driven modules (switch-case + loops)
    ├── LoginMenu.java         Welcome screen + login retry loop
    ├── DashboardMenu.java     Main hub (now: Employee Mgmt / Reports / Multithreading Demo / Logout / Exit)
    ├── EmployeeMenu.java      Register/Search/View/Update/Remove/Daily Work
    ├── ReportMenu.java        The 4 report options
    └── MultithreadingMenu.java  The 12-option Multithreading Demo submenu
```

## Multithreading Demo module

Added per the **Multithreading Assignment (v2.0)** as an isolated extension —
existing login, CRUD, validation, exceptions, and storage are untouched.
Reachable from Dashboard → option 3 → "Multithreading Demo".

| Menu # | Demo | Key classes |
|---|---|---|
| 1 | Thread and Runnable | `EmployeeReportThread`, `EmployeeReportTask`, `ThreadRunnableDemo` |
| 2 | Thread Lifecycle and Methods | `ThreadLifecycleDemo` |
| 3 | Race Condition | `RaceConditionDemo` (uses `Employee.incrementSalaryUnsafe`) |
| 4 | Fix Race Condition - synchronized | `SynchronizedFixDemo` (uses `Employee.incrementSalarySafe`) |
| 5 | Object Lock and Class Lock | `ObjectAndClassLockDemo` (uses `Employee.incrementSalarySafeBlock`, `EmployeeIdGenerator`) |
| 6 | Deadlock and Prevention | `DeadlockDemo` |
| 7 | ThreadGroup | `ThreadGroupDemo` |
| 8 | ExecutorService Thread Pool | `ExecutorPoolDemo` |
| 9 | Callable and Future | `CallableFutureDemo` |
| 10 | invokeAll and invokeAny | `InvokeAllAnyDemo`, `TotalEmployeesTask`, `ActiveEmployeesTask`, `InactiveEmployeesTask` |
| 11 | volatile - Visibility | `VolatileVisibilityDemo`, `VolatileWorker` |
| 12 | Edge Cases (E1–E9) | `EdgeCaseDemo` |

Notes:
- Every option is wrapped in `MultithreadingMenu.runSafely()`, so an unexpected
  error in any single demo is caught and the app returns to the menu instead
  of crashing.
- The Task 3–5 race-condition demos use a standalone demo `Employee` (via
  `EmployeeFactory`) that is **not** added to `EmployeeService`, so corrupted
  or in-progress salary values from the demo never leak into real reports.
- The Task 7 intentional deadlock uses daemon threads and a timed `join()`,
  so a genuine deadlock is demonstrated without ever blocking the EMS
  console loop or preventing the JVM from exiting.
- `EmployeeIdGenerator` (class-level lock demo, Task 6) is intentionally
  separate from `util.IdGenerator` (used by real employee registration) so
  the demo never disturbs real Employee IDs.

## Design notes

- **Separation of concerns**: `ui` classes only handle menus/console I/O;
  `service` classes hold business rules; `model` classes are plain data +
  behavior. This keeps each module independently extendable, as the BRS's
  maintainability/scalability requirements (Section 11) ask for.
- **Collections-based storage**: `EmployeeService` uses `java.util.ArrayList<Employee>`
  (no fixed capacity, no manual shifting on removal — `list.remove(index)` handles it).
  `getAll()`/`search()` return `Employee[]` copies via `list.toArray(new Employee[0])` so
  the rest of the app is unaffected by the underlying storage type.
- **Exceptions over return codes**: business failures (duplicate, not found,
  storage full, invalid input) are custom checked exceptions caught at the
  UI layer, where a friendly message is shown and the menu loops again.
- **Extending later**: new departments/employee types only need a new enum
  constant (+ a new `Employee` subclass for a new type); the Collections/
  File/JDBC/Spring upgrades mentioned in Section 12.3 can replace the
  storage layer inside `EmployeeService` without touching `ui` or `model`.
