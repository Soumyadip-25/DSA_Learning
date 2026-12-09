// Dijkstra's Shortest Path Algorithm
// Concept: Graph + Greedy Algorithm + Priority Queue

// Problem statement: Given a weighted graph and a source vertex, find the shortest distance from the source to every other vertex.

// Dijkstra's algorithm works only when all edge weights are non-negative.


import java.util.*;

public class DijkstraShortestPath {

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

        int source = sc.nextInt();

        long[] distance = new long[vertices];
        Arrays.fill(distance, Long.MAX_VALUE);

        PriorityQueue<long[]> pq =
            new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));

        distance[source] = 0;
        pq.add(new long[]{source, 0});

        while (!pq.isEmpty()) {

            long[] current = pq.poll();

            int node = (int) current[0];
            long dist = current[1];

            if (dist != distance[node]) {
                continue;
            }

            for (Edge edge : graph.get(node)) {

                int next = edge.destination;
                long newDistance = dist + edge.weight;

                if (newDistance < distance[next]) {

                    distance[next] = newDistance;

                    pq.add(new long[]{next, newDistance});
                }
            }
        }

        System.out.println("Shortest distances from source " + source + ":");

        for (int i = 0; i < vertices; i++) {

            if (distance[i] == Long.MAX_VALUE) {
                System.out.println(source + " -> " + i + " = Unreachable");
            } else {
                System.out.println(source + " -> " + i + " = " + distance[i]);
            }
        }

        sc.close();
    }
}
