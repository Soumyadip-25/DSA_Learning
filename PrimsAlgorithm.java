// Minimum Spanning Tree Using Prim's Algorithm
// Concept: Graph + Greedy Algorithm + Priority Queue

// Problem statement: Given a connected, undirected, weighted graph, find the Minimum Spanning Tree (MST) using Prim's algorithm.

// A Minimum Spanning Tree connects all vertices with the minimum possible total edge weight without forming a cycle.


import java.util.*;

public class PrimsAlgorithm {

    static class Edge {
        int destination;
        int weight;

        Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vertices = sc.nextInt();
        int edges = sc.nextInt();

        ArrayList<ArrayList<Edge>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < edges; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();

            graph.get(u).add(new Edge(v, w));
            graph.get(v).add(new Edge(u, w));
        }

        boolean[] visited = new boolean[vertices];

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        pq.add(new int[]{0, 0});

        int totalWeight = 0;
        int count = 0;

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int node = current[0];
            int weight = current[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;

            totalWeight += weight;
            count++;

            for (Edge edge : graph.get(node)) {

                if (!visited[edge.destination]) {

                    pq.add(new int[]{
                        edge.destination,
                        edge.weight
                    });
                }
            }
        }

        if (count != vertices) {
            System.out.println("Minimum Spanning Tree does not exist.");
        } else {
            System.out.println(
                "Minimum Spanning Tree Weight: " + totalWeight
            );
        }

        sc.close();
    }
}
