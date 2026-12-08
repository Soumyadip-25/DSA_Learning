// Activity Selection Problem
// Topic: Greedy Algorithm

// Problem: Given activities with start and finish times, select the maximum number of activities that can be performed by a single person. Only one activity can be performed at a time.

import java.util.Scanner;
import java.util.Arrays;

public class ActivitySelection {

    static class Activity {
        int start;
        int finish;

        Activity(int start, int finish) {
            this.start = start;
            this.finish = finish;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of activities: ");
        int n = sc.nextInt();

        Activity[] activities = new Activity[n];

        System.out.println("Enter start times:");

        int[] start = new int[n];

        for (int i = 0; i < n; i++) {
            start[i] = sc.nextInt();
        }

        System.out.println("Enter finish times:");

        for (int i = 0; i < n; i++) {
            int finish = sc.nextInt();

            if (finish < start[i]) {
                System.out.println("Invalid activity time.");
                sc.close();
                return;
            }

            activities[i] = new Activity(start[i], finish);
        }

        Arrays.sort(
            activities,
            (a, b) -> Integer.compare(a.finish, b.finish)
        );

        int count = 0;
        int lastFinish = Integer.MIN_VALUE;

        System.out.println("Selected activities:");

        for (Activity activity : activities) {

            if (activity.start >= lastFinish) {

                System.out.println(
                    "(" + activity.start + ", "
                    + activity.finish + ")"
                );

                count++;
                lastFinish = activity.finish;
            }
        }

        System.out.println("Maximum activities: " + count);

        sc.close();
    }
}