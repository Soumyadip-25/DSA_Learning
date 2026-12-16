// Number of Islands
// Concept: Graph + DFS + Matrix Traversal

// Problem statement: Given a 2D grid containing 1 and 0, count the number of islands.
// - 1 represents land.
// - 0 represents water.
// - Land cells connected horizontally or vertically belong to the same island.



import java.util.*;

public class NumberOfIslands {

    static void dfs(int[][] grid, int row, int col) {

        int rows = grid.length;
        int cols = grid[0].length;

        if (
            row < 0 || col < 0 ||
            row >= rows || col >= cols ||
            grid[row][col] == 0
        ) {
            return;
        }

        grid[row][col] = 0;

        dfs(grid, row + 1, col);
        dfs(grid, row - 1, col);
        dfs(grid, row, col + 1);
        dfs(grid, row, col - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] grid = new int[rows][cols];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int count = 0;

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == 1) {

                    count++;

                    dfs(grid, i, j);
                }
            }
        }

        System.out.println("Number of Islands: " + count);

        sc.close();
    }
}
