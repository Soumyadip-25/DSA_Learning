// Detect a Cycle in an Undirected Graph
// Topic: Graph – DFS

// Problem: Given an undirected graph, determine whether it contains a cycle.

import java.util.Scanner;
import java.util.ArrayList;

public class CycleDetectionGraph {

    static boolean dfs(
        int node,
        int parent,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited
    ) {

        visited[node] = true;

        for (int neighbour : graph.get(node)) {

            if (!visited[neighbour]) {

                if (dfs(neighbour, node, graph, visited)) {
                    return true;
                }

            } else if (neighbour != parent) {

                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vertices and edges: ");
        int vertices = sc.nextInt();
        int edges = sc.nextInt();

        if (vertices <= 0 || edges < 0) {
            System.out.println("Invalid graph size.");
            sc.close();
            return;
        }

        ArrayList<ArrayList<Integer>> graph =
            new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        System.out.println("Enter edges:");

        for (int i = 0; i < edges; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            if (u < 0 || u >= vertices ||
                v < 0 || v >= vertices) {

                System.out.println("Invalid vertex.");
                sc.close();
                return;
            }

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[vertices];
        boolean hasCycle = false;

        // Check every connected component
        for (int i = 0; i < vertices; i++) {

            if (!visited[i]) {

                if (dfs(i, -1, graph, visited)) {
                    hasCycle = true;
                    break;
                }
            }
        }

        if (hasCycle) {
            System.out.println("Cycle Detected");
        } else {
            System.out.println("No Cycle Detected");
        }

        sc.close();
    }
}