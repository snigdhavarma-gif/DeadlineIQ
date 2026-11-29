

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PriorityCalculator {
    public static double calculatePriority(Assignment task) {
        long daysRemaining = ChronoUnit.DAYS.between(
            LocalDate.now(), task.getDeadline()
        );

        // Harder and longer assignments with closer deadlines get higher priority.
        // Math.max prevents zero or negative denominators for overdue assignments.
        return (task.getDifficulty() * task.getEstimatedHours())
            / Math.max(1, daysRemaining);
    }
}