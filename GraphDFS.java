// Depth First Search (DFS) of a Graph
// Topic: Graph – Depth First Search

// Problem: Given an undirected graph, perform DFS traversal starting from a given vertex.

import java.util.Scanner;
import java.util.ArrayList;

public class GraphDFS {

    static void dfs(
        int node,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited
    ) {

        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbour : graph.get(node)) {

            if (!visited[neighbour]) {
                dfs(neighbour, graph, visited);
            }
        }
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

        System.out.print("Enter starting vertex: ");
        int start = sc.nextInt();

        if (start < 0 || start >= vertices) {
            System.out.println("Invalid starting vertex.");
            sc.close();
            return;
        }

        boolean[] visited = new boolean[vertices];

        System.out.println("DFS Traversal:");

        dfs(start, graph, visited);

        sc.close();
    }
}