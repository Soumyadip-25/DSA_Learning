// Detect Cycle in a Directed Graph
// Concept: Graph + DFS + Recursion Stack

// Problem statement: Given a directed graph, determine whether it contains a cycle.


import java.util.*;

public class DirectedCycleDetection {

    static boolean dfs(
        int node,
        ArrayList<ArrayList<Integer>> graph,
        boolean[] visited,
        boolean[] pathVisited
    ) {

        visited[node] = true;
        pathVisited[node] = true;

        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {

                if (dfs(neighbor, graph, visited, pathVisited)) {
                    return true;
                }

            } else if (pathVisited[neighbor]) {

                return true;
            }
        }

        pathVisited[node] = false;

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vertices = sc.nextInt();
        int edges = sc.nextInt();

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < edges; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            graph.get(u).add(v);
        }

        boolean[] visited = new boolean[vertices];
        boolean[] pathVisited = new boolean[vertices];

        boolean cycle = false;

        for (int i = 0; i < vertices; i++) {

            if (!visited[i]) {

                if (dfs(i, graph, visited, pathVisited)) {
                    cycle = true;
                    break;
                }
            }
        }

        if (cycle) {
            System.out.println("Cycle Detected");
        } else {
            System.out.println("No Cycle Detected");
        }

        sc.close();
    }
}
