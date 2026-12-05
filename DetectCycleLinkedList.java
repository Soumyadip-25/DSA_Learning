// Detect a Cycle in a Linked List
// Topic: Linked List – Floyd's Cycle Detection Algorithm

// Problem: Given a linked list, determine whether it contains a cycle. A cycle exists when a node points back to a previously visited node.

import java.util.Scanner;

public class DetectCycleLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static boolean hasCycle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        Node[] nodes = new Node[n];

        System.out.println("Enter linked list elements:");

        for (int i = 0; i < n; i++) {

            nodes[i] = new Node(sc.nextInt());

            if (head == null) {
                head = nodes[i];
                tail = nodes[i];
            } else {
                tail.next = nodes[i];
                tail = nodes[i];
            }
        }

        System.out.print("Enter cycle position (0 for no cycle): ");
        int position = sc.nextInt();

        if (position < 0 || position > n) {
            System.out.println("Invalid cycle position.");
            sc.close();
            return;
        }

        if (position > 0) {
            tail.next = nodes[position - 1];
        }

        if (hasCycle(head)) {
            System.out.println("Cycle detected");
        } else {
            System.out.println("No cycle detected");
        }

        sc.close();
    }
}