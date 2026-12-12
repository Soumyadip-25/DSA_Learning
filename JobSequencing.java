// Job Sequencing with Deadlines
// Concept: Greedy Algorithm + Sorting

// Problem statement: Given a set of jobs, each having a deadline and a profit, schedule jobs to maximize total profit.

// Each job takes exactly one unit of time, and only one job can be performed at a time.


import java.util.*;

public class JobSequencing {

    static class Job {
        char id;
        int deadline;
        int profit;

        Job(char id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Job[] jobs = new Job[n];

        int maxDeadline = 0;

        for (int i = 0; i < n; i++) {

            char id = sc.next().charAt(0);
            int deadline = sc.nextInt();
            int profit = sc.nextInt();

            jobs[i] = new Job(id, deadline, profit);

            maxDeadline = Math.max(maxDeadline, deadline);
        }

        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        char[] schedule = new char[maxDeadline + 1];

        boolean[] occupied = new boolean[maxDeadline + 1];

        int totalProfit = 0;

        System.out.print("Selected Jobs: ");

        for (Job job : jobs) {

            for (int j = Math.min(job.deadline, maxDeadline); j >= 1; j--) {

                if (!occupied[j]) {

                    occupied[j] = true;
                    schedule[j] = job.id;

                    totalProfit += job.profit;

                    break;
                }
            }
        }

        for (int i = 1; i <= maxDeadline; i++) {

            if (occupied[i]) {
                System.out.print(schedule[i] + " ");
            }
        }

        System.out.println();
        System.out.println("Maximum Profit: " + totalProfit);

        sc.close();
    }
}
