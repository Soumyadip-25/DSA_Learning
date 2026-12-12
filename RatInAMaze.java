// Rat in a Maze
// Concept: Backtracking + Recursion + Matrix

// Problem statement: Given an N × N maze, find one valid path for a rat to travel from the top-left cell (0,0) to the bottom-right cell (N-1,N-1).

// Rules:
// - 1 represents an open cell.
// - 0 represents a blocked cell.
// - The rat can move in four directions: Down, Right, Up, and Left.
// - A cell cannot be visited more than once in the same path.


import java.util.*;

public class RatInAMaze {

    static int n;

    static boolean solveMaze(
        int[][] maze,
        int[][] solution,
        int row,
        int col
    ) {

        if (row == n - 1 && col == n - 1) {

            solution[row][col] = 1;
            return true;
        }

        if (
            row < 0 || col < 0 ||
            row >= n || col >= n ||
            maze[row][col] == 0 ||
            solution[row][col] == 1
        ) {
            return false;
        }

        solution[row][col] = 1;

        // Down
        if (solveMaze(maze, solution, row + 1, col)) {
            return true;
        }

        // Right
        if (solveMaze(maze, solution, row, col + 1)) {
            return true;
        }

        // Up
        if (solveMaze(maze, solution, row - 1, col)) {
            return true;
        }

        // Left
        if (solveMaze(maze, solution, row, col - 1)) {
            return true;
        }

        // Backtracking
        solution[row][col] = 0;

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter maze size: ");
        n = sc.nextInt();

        int[][] maze = new int[n][n];
        int[][] solution = new int[n][n];

        System.out.println("Enter maze:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {
                maze[i][j] = sc.nextInt();
            }
        }

        if (
            maze[0][0] == 0 ||
            maze[n - 1][n - 1] == 0
        ) {
            System.out.println("No path exists.");
        } else if (
            solveMaze(maze, solution, 0, 0)
        ) {

            System.out.println("One possible path:");

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {
                    System.out.print(solution[i][j] + " ");
                }

                System.out.println();
            }

        } else {

            System.out.println("No path exists.");
        }

        sc.close();
    }
}
