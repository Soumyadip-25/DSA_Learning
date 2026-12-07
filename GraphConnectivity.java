// Check Whether a Graph Is Connected
// Topic: Graph – Breadth First Search (BFS)

// Problem: Given an undirected graph, determine whether every vertex is reachable from vertex 0.

import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GraphConnectivity {

    static void bfs(
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited
    ) {
        Queue<Integer> queue = new LinkedList<>();

        queue.add(0);
        visited[0] = true;

        while (!queue.isEmpty()) {

            int node = queue.poll();

            for (int neighbour : graph.get(node)) {

                if (!visited[neighbour]) {
                    visited[neighbour] = true;
                    queue.add(neighbour);
                }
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

        boolean[] visited = new boolean[vertices];

        bfs(graph, visited);

        boolean connected = true;

        for (boolean value : visited) {
            if (!value) {
                connected = false;
                break;
            }
        }

        if (connected) {
            System.out.println("Graph is Connected");
        } else {
            System.out.println("Graph is Disconnected");
        }

        sc.close();
    }
}