// Find the Lowest Common Ancestor in a Binary Tree
// Topic: Binary Tree and Recursion

// Problem: Given a binary tree and two node values, find their Lowest Common Ancestor (LCA).

// The LCA is the lowest node in the tree that has both given nodes as descendants. A node can be a descendant of itself.

import java.util.Scanner;

public class LowestCommonAncestor {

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

    static Node findLCA(Node root, int p, int q) {

        if (root == null) {
            return null;
        }

        if (root.data == p || root.data == q) {
            return root;
        }

        Node left = findLCA(root.left, p, q);
        Node right = findLCA(root.right, p, q);

        if (left != null && right != null) {
            return root;
        }

        return left != null ? left : right;
    }

    static boolean contains(Node root, int value) {

        if (root == null) {
            return false;
        }

        if (root.data == value) {
            return true;
        }

        return contains(root.left, value)
            || contains(root.right, value);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Create binary tree:");

        Node root = buildTree(sc);

        System.out.print("Enter first node: ");
        int p = sc.nextInt();

        System.out.print("Enter second node: ");
        int q = sc.nextInt();

        if (!contains(root, p) || !contains(root, q)) {
            System.out.println("One or both nodes not found.");
        } else {
            Node lca = findLCA(root, p, q);

            System.out.println(
                "Lowest Common Ancestor: " + lca.data
            );
        }

        sc.close();
    }
}