import java.util.ArrayList;
import java.time.LocalDate;

public class Dashboard {

    // ANSI escape codes provide color and formatting in the terminal.
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String RED = "\u001B[31m";
    public static final String BOLD = "\u001B[1m";

    public static void display(ArrayList<Assignment> assignments) {

        int total = assignments.size();
        int completed = 0;
        int overdue = 0;

        // Only unfinished assignments can be considered overdue.
        for (Assignment task : assignments) {
            if (task.isCompleted()) {
                completed++;
            } else if (task.getDeadline().isBefore(LocalDate.now())) {
                overdue++;
            }
        }

        // Pending assignments include overdue assignments.
        int pending = total - completed;

        // Avoid division by zero when no assignments have been added.
        double percentage = total == 0 ? 0 :
                (double) completed / total * 100;

        // Each block represents 5% of the overall completion progress.
        int filled = (int) (percentage / 5);

        String bar = "█".repeat(filled)
                + "░".repeat(20 - filled);

        System.out.println(CYAN + BOLD +
                "\n========== DEADLINE IQ ==========" + RESET);

        System.out.println("Plan smarter. Stay ahead.");
        System.out.println("--------------------------------");

        System.out.println("Total tasks: " + total);
        System.out.println(YELLOW + "Pending: " + pending + RESET);
        System.out.println(GREEN + "Completed: " + completed + RESET);
        System.out.println(RED + "Overdue: " + overdue + RESET);

        System.out.printf("Progress: %s%s%s %.1f%%%n",
                GREEN, bar, RESET, percentage);

        System.out.println("--------------------------------");
    }
}