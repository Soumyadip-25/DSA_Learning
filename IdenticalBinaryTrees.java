// Check Whether Two Binary Trees Are Identical
// Topic: Binary Trees and Recursion

// Problem: Given two binary trees, check whether they are identical.

// Two trees are identical if:
// - Their structures are the same.
// - Their corresponding nodes contain the same values.

import java.util.Scanner;

public class IdenticalBinaryTrees {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node buildTree(Scanner sc) {

        System.out.print("Enter node value (-1 for null): ");
        int value = sc.nextInt();

        if (value == -1) {
            return null;
        }

        Node root = new Node(value);

        System.out.println("Enter left child of " + value);
        root.left = buildTree(sc);

        System.out.println("Enter right child of " + value);
        root.right = buildTree(sc);

        return root;
    }

    static boolean isIdentical(Node root1, Node root2) {

        if (root1 == null && root2 == null) {
            return true;
        }

        if (root1 == null || root2 == null) {
            return false;
        }

        if (root1.data != root2.data) {
            return false;
        }

        return isIdentical(root1.left, root2.left)
            && isIdentical(root1.right, root2.right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Create first tree:");
        Node root1 = buildTree(sc);

        System.out.println("Create second tree:");
        Node root2 = buildTree(sc);

        if (isIdentical(root1, root2)) {
            System.out.println("Trees are Identical");
        } else {
            System.out.println("Trees are Not Identical");
        }

        sc.close();
    }
}