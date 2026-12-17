// Gas Station
// Concept: Greedy Algorithm + Circular Array

// Problem statement: There are n gas stations arranged in a circle.

// Each station provides some amount of gas, and travelling to the next station consumes some gas.

// Find the starting station index from which you can complete the entire circular journey. Return -1 if no valid starting station exists.


import java.util.*;

public class GasStation {

    public static int findStartingStation(int[] gas, int[] cost) {

        int totalGas = 0;
        int totalCost = 0;

        int currentTank = 0;
        int start = 0;

        for (int i = 0; i < gas.length; i++) {

            totalGas += gas[i];
            totalCost += cost[i];

            currentTank += gas[i] - cost[i];

            if (currentTank < 0) {

                start = i + 1;
                currentTank = 0;
            }
        }

        if (totalGas < totalCost) {
            return -1;
        }

        return start;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of stations: ");
        int n = sc.nextInt();

        int[] gas = new int[n];
        int[] cost = new int[n];

        System.out.println("Enter gas available:");

        for (int i = 0; i < n; i++) {
            gas[i] = sc.nextInt();
        }

        System.out.println("Enter travel costs:");

        for (int i = 0; i < n; i++) {
            cost[i] = sc.nextInt();
        }

        System.out.println(
            "Starting Station Index: " +
            findStartingStation(gas, cost)
        );

        sc.close();
    }
}
