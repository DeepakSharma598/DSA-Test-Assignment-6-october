public class MagicPortal {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 8},
            {3, 6, 10},
            {7, 9, 12}
        };
        int target = 9;
        int n = matrix.length, m = matrix[0].length;
        int i = 0, j = m - 1;
        while (i < n && j >= 0) {
            if (matrix[i][j] == target) {
                System.out.println("Activated");
                return;
            } else if (matrix[i][j] > target) {
                j--;
            } else {
                i++;
            }
        }
        System.out.println("Failed");
    }
}
