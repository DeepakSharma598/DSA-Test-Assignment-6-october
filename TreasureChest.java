public class TreasureChest {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3};
        int key = 2;
        int left = 0, right = arr.length - 1, res = -1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == key) {
                res = mid;
                left = mid + 1;
            } else if (arr[mid] < key)
                left = mid + 1;
            else
                right = mid - 1;
        }
        System.out.println(res);
    }
}
