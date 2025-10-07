public class TowerOfTemples {
    static int moves = 0;

    static void solve(int n, char source, char helper, char destination) {
        if (n == 1) {
            moves++;
            return;
        }
        solve(n - 1, source, destination, helper);
        moves++;
        solve(n - 1, helper, source, destination);
    }

    public static void main(String[] args) {
        int n = 3;
        solve(n, 'A', 'B', 'C');
        System.out.println(moves);
    }
}
