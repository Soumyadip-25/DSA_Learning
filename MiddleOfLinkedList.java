// Find the Middle Element of a Linked List
// Topic: Linked List – Slow and Fast Pointers

// Problem: Create a singly linked list and find its middle element. If the list has an even number of nodes, print the second middle element.

import java.util.Scanner;

public class MiddleOfLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node findMiddle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        System.out.println("Enter linked list elements:");

        for (int i = 0; i < n; i++) {

            int value = sc.nextInt();
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        if (head == null) {
            System.out.println("Linked list is empty.");
        } else {
            Node middle = findMiddle(head);
            System.out.println("Middle Element: " + middle.data);
        }

        sc.close();
    }
}