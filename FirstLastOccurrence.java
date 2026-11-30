// Find the first and last occurrence of an element in a sorted array
// Find the first and last index of a target element in a sorted array using Binary Search.


import java.util.Scanner;

public class FirstLastOccurrence {

    static int findFirst(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;
        int result = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {

                result = mid;
                high = mid - 1;

            } else if (arr[mid] < target) {

                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        return result;
    }

    static int findLast(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;
        int result = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {

                result = mid;
                low = mid + 1;

            } else if (arr[mid] < target) {

                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter sorted elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        int first = findFirst(arr, target);
        int last = findLast(arr, target);

        if (first == -1) {

            System.out.println("Element not found");

        } else {

            System.out.println("First occurrence: " + first);
            System.out.println("Last occurrence: " + last);
        }

        sc.close();
    }
}
