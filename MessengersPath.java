public class MessengersPath {
    public static void main(String[] args) {
        int[][] grid = {
            {0, 0, 0},
            {0, 1, 0},
            {0, 0, 0}
        };
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] reachable = new boolean[n][m];
        reachable[0][0] = grid[0][0] == 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    if (i > 0 && reachable[i - 1][j]) reachable[i][j] = true;
                    if (j > 0 && reachable[i][j - 1]) reachable[i][j] = true;
                }
            }
        }

        if (reachable[n - 1][m - 1])
            System.out.println("true");
        else
            System.out.println("false");
    }
}
