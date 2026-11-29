// Find the most frequent element in an array
// Find the element that appears the maximum number of times.


import java.util.Scanner;
import java.util.HashMap;

public class MostFrequentElement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element: ");
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFrequency = 0;
        int mostFrequent = arr[0];

        for (int num : map.keySet()) {

            if (map.get(num) > maxFrequency) {

                maxFrequency = map.get(num);
                mostFrequent = num;
            }
        }

        System.out.println("Most frequent element: " + mostFrequent);
        System.out.println("Frequency: " + maxFrequency);

        sc.close();
    }
}
