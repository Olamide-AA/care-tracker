# Care Tracker – Requirements

Nov 21, 2026 · @Olamide

**Problem statement.** A caregiver (especially a new hire, float staff, or agency worker) who is not familiar with a resident may not know their routine, what care they receive, how they receive care, how they ambulate, or their likes and dislikes. A resident might not receive adequate care, and a caregiver might be lost on how to assist them. A hub of necessary information regarding a resident's care will reduce this gap of knowledge for caregivers.

## Functional requirements

Version 1 commits to the Must requirements: a caregiver logs in, sees only their assigned residents, acknowledges new information, and logs care against due times.

| ID | Requirement | Priority |
| --- | --- | --- |
| FR-1 | The system shall require staff to log in with a username and password. | Must |
| FR-2 | The system shall allow a nurse to assign a caregiver to a group of residents for a shift. | Must |
| FR-3 | The system shall display the caregiver's current assignment immediately after login. | Must |
| FR-4 | The system shall show a caregiver only the residents on their current assignment. | Must |
| FR-5 | The system shall store a care profile for each resident containing: level of care, mobility and ambulation, fall risk, diet, daily routine, and likes and dislikes. | Must |
| FR-6 | The system shall allow a nurse or med tech to add special care instructions to a resident (for example, turn every 2 hours). | Must |
| FR-7 | When a caregiver opens a resident's profile, the system shall first display any unacknowledged new information and special instructions. | Must |
| FR-8 | The system shall require the caregiver to acknowledge new information before accessing that resident's tasks. | Must |
| FR-9 | The system shall display each assigned resident's care tasks with their due times. | Must |
| FR-10 | The system shall allow a caregiver to mark a task as completed or refused, with an optional note. | Must |
| FR-11 | The system shall record the date, time, and staff member for every logged task. | Must |
| FR-12 | The system shall display overdue tasks at the top of the assignment view. | Should |
| FR-13 | The system shall allow staff to record a fall, with the time and a note. | Should |
| FR-14 | The system shall allow staff to record a resident's current location (for example, dining room or out of facility). | Should |
| FR-15 | The system shall generate a shift handoff summary listing refused care, falls, observations, and residents out of the facility. | Should |
| FR-16 | The system shall allow staff to log observations and resident requests. | Could |
| FR-17 | The system shall mark residents whose information changed since the caregiver's last shift. | Could |
| FR-18 | The assignment view shall show the shift window (start and end date-time) and the number of assigned residents. | Must |
| FR-19 | For each assigned resident, the system shall show the number of tasks due within the shift window and how many are overdue. | Must |
| FR-20 | When a shift ends, the system shall mark every pending task due in that shift as Missed and record the assigned caregiver. | Must |
| FR-21 | The system shall flag residents with tasks missed by the previous shift, and allow a nurse to reassign a missed task to the current shift. | Should |
| FR-22 | The system shall allow a caregiver to mark a task as Excused only with a reason selected from a list (for example: out of facility, hospital, appointment). | Must |
| FR-23 | When a resident is marked out of facility, the system shall suggest Excused for that resident's tasks due while they are away. | Could |
| FR-24 | The system shall keep a history of every state change for each task, recording the old state, new state, time, and staff member. | Must |
| FR-25 | The system shall reject logging a timed task before its completion window opens (default: 1 hour before the due time). | Must |
| FR-26 | The system shall allow logging a task after its completion window closes, recording the actual time it was logged. | Should |
| FR-27 | The system shall support anytime tasks whose completion window is the whole shift. | Should |
| FR-28 | Wherever logged care is shown to a nurse (task history, handoff summary), the system shall display each task's due time next to the time it was logged. | Should |

## Non-functional requirements

Access follows the minimum-necessary rule: each role sees only what its work requires.

| ID | Requirement | Type | Priority |
| --- | --- | --- | --- |
| NFR-1 | Only nurses and med techs shall have access to medication information. | Security | Must |
| NFR-2 | Only nurses shall have access to detailed diagnoses and psychiatric notes. | Security | Must |
| NFR-3 | Caregivers shall see only the resident information needed to give care. | Security | Must |
| NFR-4 | Logged care entries shall not be deleted; corrections shall be added as new entries. | Data integrity | Should |
| NFR-5 | A caregiver shall reach any assigned resident's profile within 3 menu selections after login. | Usability | Should |
| NFR-6 | The system shall use fictional resident data only. | Constraint | Must |
| NFR-7 | All residents, tasks, shifts, and task history shall be stored in a database so data persists between sessions. | Persistence | Must |

## Use cases

Three use cases cover the core caregiver flow for version 1: log in, review a resident, and log care.

| Actor | Use cases |
| --- | --- |
| Caregiver | UC-1 Log in and view assignment · UC-2 Review resident and acknowledge new information · UC-3 Log a care task |
| Nurse | Assign caregivers (FR-2) · Add special instructions (FR-6) |
| Med tech | Add special instructions (FR-6) |

### UC-1: Log in and view assignment

- **Primary actor:** Caregiver
- **Precondition:** The caregiver has an account, and a nurse has assigned them residents for this shift.
- **Trigger:** The caregiver starts their shift.

**Main success scenario**

1. The caregiver enters their username and password.
2. The system verifies the credentials.
3. The system displays the caregiver's assignment: only their assigned residents.
4. The system lists overdue tasks at the top of the view.
5. The caregiver selects a resident (continues in UC-2).

**Alternate and exception flows**

- 2a. Credentials are invalid: the system shows an error and asks the caregiver to try again.
- 3a. The caregiver has no assignment for this shift: the system shows "No assignment yet. Please see your nurse."

* **Postcondition:** The caregiver sees only their assigned residents.
* **Related requirements:** FR-1, FR-3, FR-4, FR-12

### UC-2: Review resident and acknowledge new information

- **Primary actor:** Caregiver
- **Precondition:** The caregiver is logged in (UC-1).
- **Trigger:** The caregiver selects a resident from their assignment.

**Main success scenario**

1. The system checks for new information or special instructions the caregiver has not acknowledged.
2. The system displays the new information and special instructions.
3. The caregiver acknowledges them.
4. The system records the acknowledgment with the date, time, and caregiver.
5. The system displays the resident's care profile and today's care tasks with due times.

**Alternate and exception flows**

- 1a. There is no unacknowledged information: the system goes straight to step 5.
- 3a. The caregiver does not acknowledge: the system keeps the resident's tasks locked and returns to the assignment view.

* **Postcondition:** The caregiver has seen all new information before giving care.
* **Related requirements:** FR-5, FR-6, FR-7, FR-8, FR-9

### UC-3: Log a care task

- **Primary actor:** Caregiver
- **Precondition:** The caregiver is viewing a resident's tasks (UC-2).
- **Trigger:** The caregiver finishes, or attempts, a care task.

**Main success scenario**

1. The caregiver selects a task.
2. The caregiver marks it as completed.
3. The caregiver optionally adds a note.
4. The system records the status, note, date, time, and caregiver.
5. The system removes the task from the due and overdue lists.

**Alternate and exception flows**

- 2a. The resident refuses care: the caregiver marks the task as refused, and the system adds it to the shift handoff summary (FR-15).
- 2b. The task's completion window has not opened yet: the system rejects the entry and shows when the task can be logged (FR-25).
- 4a. The task was already logged: the system shows who logged it and when, and does not log it twice.
- 4b. The caregiver logged it by mistake: the system keeps the original entry and records a correction as a new entry (NFR-4).

* **Postcondition:** The task's status is recorded with a timestamp and the caregiver who logged it.
* **Related requirements:** FR-10, FR-11, FR-15, NFR-4

## Design notes from prototyping

Prototyping the assignment view raised two questions: what happens to tasks the previous shift missed, and how "due" is defined. These notes record the decisions.

### Task states

Every care task has a **current state**: **Pending**, **Completed**, **Refused**, **Excused**, or **Missed**. Completed and Excused are final. Refused and Missed can still become Completed: a refused task when the resident accepts on re-approach in the same shift, and a missed task when a later shift completes it. Every change is also kept in the task's **state history** (FR-24), so a missed task that is later completed still shows that it was missed.

- **Pending → Completed:** the caregiver logs the task as done (UC-3).
- **Pending → Refused:** the resident declines care (UC-3, flow 2a).
- **Refused → Completed:** the resident accepts on re-approach during the same shift.
- **Pending → Excused:** the task cannot happen for a reason outside anyone's control, such as the resident being out with family (FR-22).
- **Pending → Missed:** the shift ends before the task is logged (FR-20).
- **Missed → Completed:** a later shift completes the missed task (FR-21). Example: a shower missed on the 6–2 shift is given on the 2–10 shift. Its current state becomes Completed, and its history still shows it was missed by the 6–2 shift.
- A missed task nobody completes stays **Missed**. At shift end, a Refused task stays **Refused**; it never becomes Missed.

Refused and Excused are separate states because the system treats them differently. Neither is overdue, and neither counts against the caregiver the way Missed does. **Refused** means care was offered and declined, so the nurse needs to know. **Excused** means care could not happen at all, so it always carries a reason. Both appear in the handoff summary (FR-15).

**Overdue is not a state.** It is a Pending task whose due time has passed, calculated from the clock rather than stored, the same way "tasks this shift" is calculated.

A missed task is never silently moved to the next shift. It stays recorded against the shift that missed it, the next caregiver sees it flagged on that resident, and the nurse decides whether it still needs doing (FR-21). Some tasks expire (a 1:00 PM reposition), while others still need doing (a missed shower).

&#91;embedded content: task states · 5 states, 7 transitions\]

Every task starts Pending. Completed and Excused are final; Refused and Missed can still become Completed, and the task's history keeps every step.

### Shifts and "due this shift"

- **Shift** is its own concept: a start date-time, an end date-time, a caregiver, and their assigned residents.
- "Tasks this shift" is **calculated, not stored**: a task counts if its due time falls inside the shift window. This keeps one source of truth.
- Shift times use full **date-times**, not just times, so overnight shifts (10:00 PM – 6:00 AM) work correctly.

### Completion windows

A task can only be logged close to when it actually happens, so nobody can mark a 5:00 PM task done at 2:00 PM.

- Each timed task has a **completion window**: by default, 1 hour before to 1 hour after its due time (5:00 PM task → 4:00–6:00 PM).
- **Too early:** the system blocks the entry (FR-25).
- **After the due time:** the system still allows the entry (FR-26). There is no separate "late" status: the due time and logged time are both recorded, so lateness can be calculated, and the nurse sees them side by side (FR-28). Blocking late entries would push staff to give care without recording it, which is worse.
- **Anytime tasks** (for example, a shower due sometime this shift) use the whole shift as their window (FR-27).
- The system uses its own clock for timestamps; staff cannot type in a time.

### Interface

Version 1 has a **Swing (JFrame) graphical interface**, built in three layers so the interface never holds the rules:

1. **Domain classes** (Task, Resident, Shift, and the rest) hold all the rules, with unit tests and no interface code.
2. **A database layer** saves and loads those objects in SQLite through JDBC, so data survives between sessions (NFR-7).
3. **The Swing interface** goes on top last and only calls the domain classes. Its screens follow the prototype: login, acknowledgment, assignment view, and resident view.

If the interface runs late, the layers underneath still work and can be demonstrated on their own.

## Class diagram

Eleven classes and three enums cover version 1. Each action lives on the class whose data it changes, and the acting staff member is passed in so the class can check their role.

&#91;embedded content: class diagram · 11 classes, 3 enums\]

CareSystem holds all staff, residents, and shifts and handles login. Overdue and the handoff summary are calculated (Task.isOverdue, Shift.handoffSummary), not stored. Role checks happen inside methods that take `by: Staff`: for example, only a nurse or med tech can add a special instruction.

**Shared residents.** Each Shift object is one caregiver's shift with their residents. The same resident can appear in several caregivers' shifts at once (for example, a two-person assist), and a nurse can add or remove residents at any time for flexibility. Tasks are shared: either assigned caregiver can log a task, it only needs logging once, and the log records who did it. A task still pending at the end of the shift window is marked Missed against every caregiver who had that resident.

**New information.** Everything a caregiver must acknowledge is a **ResidentUpdate** with a type: a special instruction, a care profile change (for example, a diet change), or a new resident. Changing a care profile creates a ResidentUpdate automatically, so no change reaches the floor silently. "New information" is calculated, not stored: `Resident.newUpdatesFor(staff)` returns the updates that caregiver has not acknowledged yet.

## Out of scope (Won't have in version 1)

These came up during elicitation but are separate systems on their own:

- Messaging between staff, families, and the nurse
- Integration with the time clock (clock-in status)
- Medication administration records
- Real-time pop-up notifications (FR-12 covers due tasks instead)
- Integration with an existing EHR such as Yardi
