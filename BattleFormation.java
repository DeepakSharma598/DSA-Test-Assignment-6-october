public class BattleFormation {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 3, 5},
            {7, 10, 11},
            {16, 20, 30}
        };
        int target = 10;
        int n = matrix.length, m = matrix[0].length;
        int left = 0, right = n * m - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int val = matrix[mid / m][mid % m];
            if (val == target) {
                System.out.println("True");
                return;
            } else if (val < target)
                left = mid + 1;
            else
                right = mid - 1;
        }
        System.out.println("False");
    }
}
