public class RainwaterPond {
    public static void main(String[] args) {
        int[][] village = {
            {1, 0, 1},
            {0, 1, 0},
            {1, 0, 1}
        };

        int rows = village.length;
        int cols = village[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int pondCount = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (village[row][col] == 1 && !visited[row][col]) {
                    visitPond(village, visited, row, col, rows, cols);
                    pondCount++;
                }
            }
        }

        System.out.println(pondCount);
    }

    public static void visitPond(int[][] village, boolean[][] visited, int row, int col, int totalRows, int totalCols) {
        if (row < 0 || col < 0 || row >= totalRows || col >= totalCols) return;
        if (village[row][col] == 0 || visited[row][col]) return;

        visited[row][col] = true;

        visitPond(village, visited, row + 1, col, totalRows, totalCols);
        visitPond(village, visited, row - 1, col, totalRows, totalCols);
        visitPond(village, visited, row, col + 1, totalRows, totalCols);
        visitPond(village, visited, row, col - 1, totalRows, totalCols);
    }
}
