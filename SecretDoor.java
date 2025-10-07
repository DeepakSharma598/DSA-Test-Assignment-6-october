public class SecretDoor {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9};
        int key = 7;
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == key) {
                System.out.println(mid);
                return;
            } else if (arr[mid] < key)
                left = mid + 1;
            else
                right = mid - 1;
        }
        System.out.println(-1);
    }
}
