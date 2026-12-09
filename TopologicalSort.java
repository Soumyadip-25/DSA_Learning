// Topological Sort Using Kahn's Algorithm
// Concept: Directed Graph + BFS + Indegree

// Problem statement: Given a Directed Acyclic Graph (DAG), print a topological ordering of its vertices.

// A topological ordering is a linear ordering in which every directed edge \(u \rightarrow v\) places \(u\) before \(v\).


import java.util.*;

public class TopologicalSort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vertices = sc.nextInt();
        int edges = sc.nextInt();

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[vertices];

        for (int i = 0; i < edges; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            graph.get(u).add(v);
            indegree[v]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < vertices; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();

            result.add(node);

            for (int neighbor : graph.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        if (result.size() != vertices) {

            System.out.println("Cycle detected! Topological sorting not possible.");

        } else {

            System.out.println("Topological Order:");

            for (int node : result) {
                System.out.print(node + " ");
            }
        }

        sc.close();
    }
}
