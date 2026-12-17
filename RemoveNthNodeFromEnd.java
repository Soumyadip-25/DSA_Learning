// : Remove Nth Node From End of Linked List
// Concept: Linked List + Two Pointers

// Problem statement: Given a singly linked list, remove the Nth node from the end and return the updated linked list.


import java.util.*;

public class RemoveNthNodeFromEnd {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node removeNth(Node head, int n) {

        Node dummy = new Node(0);
        dummy.next = head;

        Node fast = dummy;
        Node slow = dummy;

        // Move fast pointer n+1 steps
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        // Move both pointers together
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        // Remove the required node
        slow.next = slow.next.next;

        return dummy.next;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int size = sc.nextInt();

        Node head = null;
        Node tail = null;

        System.out.println("Enter linked list elements:");

        for (int i = 0; i < size; i++) {

            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        if (n <= 0 || n > size) {
            System.out.println("Invalid N");
        } else {

            head = removeNth(head, n);

            Node temp = head;

            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
        }

        sc.close();
    }
}
