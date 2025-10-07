public class MagicalStaircase {
    public static void main(String[] args) {
        int n = 4;
        if (n <= 2) {
            System.out.println(n);
            return;
        }
        int a = 1, b = 2, ways = 0;
        for (int i = 3; i <= n; i++) {
            ways = a + b;
            a = b;
            b = ways;
        }
        System.out.println(ways);
    }
}
