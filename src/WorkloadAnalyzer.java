import java.util.ArrayList;
import java.util.TreeMap;
import java.time.LocalDate;

public class WorkloadAnalyzer {
    public static void analyzeWorkload(ArrayList<Assignment> assignments) {

        // TreeMap keeps deadlines in chronological order.
        TreeMap<LocalDate, Double> workload = new TreeMap<>();

        for (Assignment task : assignments) {
            if (task.isCompleted()) {
                continue;
            }

            LocalDate date = task.getDeadline();

            // Combine estimated hours for assignments with the same deadline.
            double hours = workload.getOrDefault(date, 0.0);
            workload.put(date, hours + task.getEstimatedHours());
        }

        for (LocalDate date : workload.keySet()) {
            double hours = workload.get(date);

            // Limit the bar to 20 blocks to keep the display readable.
            int blocks = (int) Math.min(20, Math.ceil(hours));

            String bar = "█".repeat(blocks);

            boolean overdue = date.isBefore(LocalDate.now());

            // Highlight overdue deadlines and workloads exceeding six hours.
            String color = overdue || hours > 6 ?
                    Dashboard.RED : Dashboard.GREEN;

            System.out.printf("%s | %s%s%s %.1f hours%n",
                    date, color, bar, Dashboard.RESET, hours);

            if (overdue) {
                System.out.println(Dashboard.RED
                        + "Warning: Overdue assignments!"
                        + Dashboard.RESET);
            }

            if (hours > 6) {
                System.out.println(Dashboard.RED
                        + "Warning: Heavy workload!"
                        + Dashboard.RESET);
            }
        }
    }
}