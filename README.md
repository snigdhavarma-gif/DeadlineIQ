
# DeadlineIQ: Assignment Workload Predictor

A Java-based command-line application that helps college students prioritize assignments, manage workloads, and plan their study time.

## The Problem

College students often have multiple assignments with overlapping deadlines. It can be difficult to decide which assignment to start first and how much time to dedicate to each one. This can lead to procrastination, missed deadlines, and last-minute workload buildup.

Traditional assignment trackers show students what is due but do not necessarily help them decide how to manage their workload.

DeadlineIQ helps students make better decisions by analyzing deadlines, difficulty levels, estimated completion times, and available study hours.

## How It Works

Users enter assignments along with their deadlines, difficulty levels, and estimated completion hours. DeadlineIQ stores this information in a CSV file and uses it to calculate priorities, identify heavy workload days, recommend study start dates, and generate daily study plans.

### System Diagram

![DeadlineIQ System Diagram](docs/system-diagram.png)

### Interactive Dashboard

The dashboard displays:

- Total assignments
- Pending assignments
- Completed assignments
- Overdue assignments
- Overall completion percentage and progress bar

The application uses color-coded statuses and visual progress indicators to make information easier to understand.

### Priority Calculation

The priority score is calculated using:

Priority = (Difficulty × Estimated Hours) / Maximum(1, Days Remaining)

Assignments with higher difficulty, greater estimated workload, and closer deadlines receive higher priority scores.

Math.max() prevents division by zero and negative denominators for assignments that are due today or overdue.

### Workload Analysis

The program groups pending assignments by deadline and calculates the total estimated hours for each date.

Visual workload bars display the estimated workload, and warnings are shown when the workload exceeds six hours or assignments are overdue.

### Study Schedule Recommendations

The program calculates how many days an assignment requires based on the user's available daily study hours.

It then recommends a start date and warns the user if the recommended start date has already passed or if an assignment is overdue.

### Smart Study Planner

The Smart Study Planner includes two features:

#### Deadline Risk Radar

The Risk Radar compares an assignment's estimated completion hours with the available study time before its deadline.

Assignments are classified as:

- ON TRACK: Requires less than 75% of available study time.
- AT RISK: Requires 75% to 100% of available study time.
- CRITICAL: Requires more than 100% of available study time or is overdue.

Color-coded warnings help users identify assignments that require immediate attention.

#### Today's Game Plan

Users enter the number of hours they have available to study today.

The program:

1. Filters out completed assignments.
2. Sorts pending assignments by priority.
3. Allocates study time to each assignment in priority order.
4. Updates the remaining available study time after each allocation.
5. Displays the recommended study plan using visual bars.

The algorithm uses Math.min() to ensure that the allocated study time never exceeds the user's available hours.

### Completion Tracking

Users can mark assignments as completed. Completed assignments remain visible but are excluded from priority rankings, workload analysis, and study recommendations.

Completion status is saved between sessions, and the dashboard updates automatically.

### Reset Functionality

Users can reset all assignments after confirming their decision. This prevents accidental deletion of assignment data.

## Tech Stack

- **Language:** Java 17
- **Development Environment:** Visual Studio Code
- **Libraries:** java.util, java.time, java.io
- **Data Storage:** CSV
- **Interface:** Command-line interface
- **Version Control:** Git and GitHub
- **External APIs:** None

## Project Structure

- `src/Main.java` - Main menu, input validation, and user interaction
- `src/Assignment.java` - Assignment data and completion status
- `src/AssignmentStorage.java` - CSV file storage
- `src/PriorityCalculator.java` - Priority score calculations
- `src/WorkloadAnalyzer.java` - Workload analysis and visual bars
- `src/StudyScheduler.java` - Study schedule recommendations
- `src/SmartStudyPlanner.java` - Risk Radar and daily study planning
- `src/Dashboard.java` - Dashboard, progress bar, and terminal colors
- `tests/` - Testing files
- `docs/` - Project documentation and system diagram

## Installation and Usage

### Requirements

- Java Development Kit (JDK) 17 or later
- Git

### Clone the Repository

```bash
git clone https://github.com/snigdhavarma-gif/DeadlineIQ.git
cd DeadlineIQ
```

### Compile and Run

```bash
javac src/*.java
java -cp src Main
```

No external dependencies are required.

## Example Usage

### Main Menu

```text
========== DEADLINE IQ ==========
Plan smarter. Stay ahead.
--------------------------------
Total tasks: 0
Pending: 0
Completed: 0
Overdue: 0
Progress: ░░░░░░░░░░░░░░░░░░░░ 0.0%
--------------------------------
1. Add assignment
2. View assignments
3. View priorities
4. Analyze workload
5. Recommend study schedule
6. Smart Study Planner
7. Mark assignment as complete
8. Reset all assignments
9. Exit
```

### Adding an Assignment

```text
Enter your choice: 1
Enter assignment name: Math Homework
Enter deadline (YYYY-MM-DD): 2026-12-10
Enter difficulty (1-5): 4
Enter estimated hours: 6
Assignment added successfully!
```

### Study Schedule Recommendation

```text
Enter your choice: 5
Available study hours per day: 3

Assignment: Math Homework
Days needed: 2
Recommended start: 2026-12-09
Deadline: 2026-12-10
```

### Smart Study Planner

```text
===== SMART STUDY PLANNER =====

1. Deadline Risk Radar
2. Today's Game Plan
3. Return to main menu
```

### Today's Game Plan

Example with five available study hours:

```text
===== TODAY'S GAME PLAN =====

Available study time: 5.0 hours
----------------------------------------
1. Math Homework     ████████████████████ 5.00 hours
----------------------------------------
Total allocated: 5.00 hours
Remaining time: 0.00 hours
```

Assignment data is automatically saved in `assignments.csv` and loaded when the program restarts.

## Roadmap

### Completed MVP Features

- [x] Add and view assignments
- [x] Save and load assignment data using CSV
- [x] Calculate and rank assignment priorities
- [x] Identify heavy workload days
- [x] Recommend study schedules

### Additional Completed Features

- [x] Track assignment completion
- [x] Save completion status between sessions
- [x] Exclude completed assignments from workload calculations
- [x] Reset assignments with confirmation
- [x] Validate user inputs
- [x] Create an interactive dashboard
- [x] Display assignment completion progress
- [x] Identify overdue assignments
- [x] Display visual workload bars
- [x] Implement Deadline Risk Radar
- [x] Generate daily study plans
- [x] Add color-coded assignment statuses

### Future Improvements

- [ ] Edit and delete individual assignments
- [ ] Track partial assignment progress and remaining hours
- [ ] Display weekly workload charts
- [ ] Improve time estimates using previous assignment data
- [ ] Create a combined study schedule that accounts for overlapping deadlines
- [ ] Improve daily study time allocation across competing urgent assignments
- [ ] Make workload warning thresholds customizable

## Current Limitations

### Study Time Allocation

Today's Game Plan currently uses a greedy allocation algorithm that assigns study time to the highest-priority assignment before moving to the next one.

During testing, I noticed that this can result in all available study time being allocated to one assignment, even when multiple assignments share the same deadline.

A future improvement would distribute study time more proportionally across urgent assignments while considering their deadlines, difficulty levels, and estimated remaining hours.

### Overlapping Study Schedules

Study start dates are calculated independently for each assignment. As a result, recommended study periods may overlap.

### Partial Progress

Assignments can currently be marked as completed or pending, but users cannot record partial progress or update remaining estimated hours.

### Risk Estimation

The Risk Radar evaluates each assignment independently. It does not currently account for multiple assignments competing for the same available study hours.

### Workload Threshold

The application uses a fixed six-hour threshold to identify heavy workload days.

## Testing

The application has been manually tested for:

- Adding and viewing assignments
- Saving and loading assignment data
- Priority calculations and sorting
- Workload analysis and warnings
- Study schedule recommendations
- Persistent completion tracking
- Dashboard progress updates
- Deadline Risk Radar classifications
- Daily study time allocation
- Overdue assignment detection
- Reset confirmation and cancellation
- Empty assignment lists
- Invalid menu choices
- Invalid dates and assignment numbers
- Invalid study hours

Testing also helped identify limitations in the daily study allocation algorithm, which have been included in the future roadmap.

## Demo Video

[Watch the DeadlineIQ Demo](https://youtu.be/YZpyXAXAW34)