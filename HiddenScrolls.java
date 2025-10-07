public class HiddenScrolls {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 4, 7, 11},
            {2, 5, 8, 12},
            {3, 6, 9, 16},
            {10, 13, 14, 17}
        };
        int target = 6;
        int i = 0, j = matrix[0].length - 1;
        boolean found = false;
        while (i < matrix.length && j >= 0) {
            if (matrix[i][j] == target) {
                found = true;
                break;
            } else if (matrix[i][j] > target) {
                j--;
            } else {
                i++;
            }
        }
        System.out.println(found);
    }
}
