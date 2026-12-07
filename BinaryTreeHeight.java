// Find the Height of a Binary Tree
// Topic: Binary Tree – Recursion

// Problem: Create a binary tree and find its height. Height is measured as the number of nodes on the longest path from the root to a leaf.

import java.util.Scanner;

public class BinaryTreeHeight {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node createTree(Scanner sc) {

        System.out.print("Enter node value (-1 for null): ");
        int value = sc.nextInt();

        if (value == -1) {
            return null;
        }

        Node root = new Node(value);

        System.out.println("Enter left child of " + value);
        root.left = createTree(sc);

        System.out.println("Enter right child of " + value);
        root.right = createTree(sc);

        return root;
    }

    static int height(Node root) {

        if (root == null) {
            return 0;
        }

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Create binary tree:");

        Node root = createTree(sc);

        System.out.println("Height: " + height(root));

        sc.close();
    }
}