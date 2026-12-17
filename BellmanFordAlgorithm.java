// Bellman-Ford Algorithm
// Concept: Graph + Shortest Path + Dynamic Programming

// Problem statement: Given a weighted directed graph and a source vertex, find the shortest distance from the source to every other vertex.

// Unlike Dijkstra's algorithm, Bellman-Ford can handle negative edge weights and can detect negative-weight cycles reachable from the source.


import java.util.*;

public class BellmanFordAlgorithm {

    static class Edge {
        int source;
        int destination;
        int weight;

        Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vertices = sc.nextInt();
        int edges = sc.nextInt();

        ArrayList<Edge> graph = new ArrayList<>();

        for (int i = 0; i < edges; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();

            graph.add(new Edge(u, v, w));
        }

        int source = sc.nextInt();

        long[] distance = new long[vertices];

        Arrays.fill(distance, Long.MAX_VALUE);

        distance[source] = 0;

        // Relax all edges V-1 times
        for (int i = 1; i < vertices; i++) {

            boolean updated = false;

            for (Edge edge : graph) {

                if (distance[edge.source] == Long.MAX_VALUE) {
                    continue;
                }

                long newDistance =
                    distance[edge.source] + edge.weight;

                if (newDistance < distance[edge.destination]) {

                    distance[edge.destination] = newDistance;
                    updated = true;
                }
            }

            if (!updated) {
                break;
            }
        }

        // Check for negative weight cycle
        boolean negativeCycle = false;

        for (Edge edge : graph) {

            if (distance[edge.source] == Long.MAX_VALUE) {
                continue;
            }

            if (
                distance[edge.source] + edge.weight
                < distance[edge.destination]
            ) {
                negativeCycle = true;
                break;
            }
        }

        if (negativeCycle) {

            System.out.println("Negative Weight Cycle Detected");

        } else {

            System.out.println("Shortest distances:");

            for (int i = 0; i < vertices; i++) {

                if (distance[i] == Long.MAX_VALUE) {
                    System.out.println(i + " : Unreachable");
                } else {
                    System.out.println(i + " : " + distance[i]);
                }
            }
        }

        sc.close();
    }
}
