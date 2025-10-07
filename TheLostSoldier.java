public class TheLostSoldier {
    public static void main(String[] args) {
        int n = 5;
        int[] arr = {0, 1, 2, 4, 5};

        int total = 0;
        for (int i = 0; i <= n; i++) {
            total += i;
        }

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        int missing = total - sum;
        System.out.println("Missing soldier number: " + missing);
    }
}
