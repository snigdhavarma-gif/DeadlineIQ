
# DeadlineIQ: Assignment Workload Predictor

A Java-based command-line application that helps college students prioritize assignments and manage their study time.

## The Problem

College students often have multiple assignments with overlapping deadlines. It can be difficult to decide which assignment to start first and how much time to dedicate to each one. This can lead to procrastination, missed deadlines, and last-minute workload buildup.

DeadlineIQ helps students make better decisions by analyzing deadlines, difficulty levels, and estimated completion times.

## How It Works

Users enter their assignments along with their deadlines, difficulty levels, and estimated completion hours. DeadlineIQ stores this information in a CSV file and uses it to calculate priorities, identify heavy workload days, and recommend study start dates.

### System Diagram

<!-- Insert updated system diagram here -->

### Priority Calculation

The priority score is calculated using:

Priority = (Difficulty × Estimated Hours) / Maximum(1, Days Remaining)

Assignments with higher priority scores are displayed first.

### Workload Analysis

The program groups pending assignments by deadline and calculates the total estimated hours for each date. A warning is displayed when the workload exceeds six hours.

### Study Schedule Recommendations

The program calculates how many days an assignment requires based on the user's available daily study hours. It then recommends a start date and warns the user if they need to start immediately or if an assignment is overdue.

### Completion Tracking

Users can mark assignments as completed. Completed assignments remain visible but are excluded from priority calculations, workload analysis, and study recommendations.

## Tech Stack

- **Language:** Java 17
- **Development Environment:** Visual Studio Code
- **Libraries:** java.util, java.time, java.io
- **Data Storage:** CSV
- **Interface:** Command-line interface
- **Version Control:** Git and GitHub
- **External APIs:** None

## Project Structure

- `src/Main.java` - Main menu and user interaction
- `src/Assignment.java` - Assignment data and completion status
- `src/AssignmentStorage.java` - CSV file storage
- `src/PriorityCalculator.java` - Priority score calculations
- `src/WorkloadAnalyzer.java` - Workload analysis
- `src/StudyScheduler.java` - Study schedule recommendations
- `tests/` - Testing files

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
===== DeadlineIQ =====
1. Add assignment
2. View assignments
3. View priorities
4. Analyze workload
5. Recommend study schedule
6. Mark assignment as complete
7. Reset all assignments
8. Exit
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

Assignment data is automatically saved in assignments.csv and loaded when the program restarts.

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

### Future Improvements

- [ ] Edit and delete individual assignments
- [ ] Display weekly workload charts
- [ ] Improve time estimates using previous assignment data
- [ ] Create a combined study schedule that accounts for overlapping assignments

## Current Limitations

Study recommendations are calculated independently for each assignment, so recommended study periods may overlap. Workload warnings are based on assignment deadlines and estimated completion hours.

The application currently uses a fixed six-hour threshold to identify heavy workload days.

## Testing

The application has been manually tested for:

- Adding and viewing assignments
- Saving and loading data
- Priority calculations
- Workload analysis
- Study recommendations
- Persistent completion tracking
- Reset confirmation and cancellation
- Empty assignment lists
- Invalid menu choices, dates, and assignment numbers

## Demo Video

<!-- Insert demo video link here -->
