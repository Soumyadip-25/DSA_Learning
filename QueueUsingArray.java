// Implement a Queue Using an Array
// Topic: Queue – FIFO

// Problem: Implement a queue using an array with the following operations:
// - Enqueue: Insert an element.
// - Dequeue: Remove the front element.
// - Peek: Display the front element.
// - Display: Print all elements.

import java.util.Scanner;

public class QueueUsingArray {

    static int[] queue = new int[100];
    static int front = 0;
    static int rear = -1;
    static int size = 0;

    static void enqueue(int value) {

        if (size == queue.length) {
            System.out.println("Queue Overflow");
        } else {
            rear = (rear + 1) % queue.length;
            queue[rear] = value;
            size++;

            System.out.println(value + " inserted");
        }
    }

    static void dequeue() {

        if (size == 0) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Removed: " + queue[front]);

            front = (front + 1) % queue.length;
            size--;
        }
    }

    static void peek() {

        if (size == 0) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Front element: " + queue[front]);
        }
    }

    static void display() {

        if (size == 0) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Queue elements:");

            for (int i = 0; i < size; i++) {
                int index = (front + i) % queue.length;
                System.out.print(queue[index] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value: ");
                    int value = sc.nextInt();
                    enqueue(value);
                    break;

                case 2:
                    dequeue();
                    break;

                case 3:
                    peek();
                    break;

                case 4:
                    display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}