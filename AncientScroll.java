public class AncientScroll {
    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 8};
        int key = 7;
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                index = i;
                break;
            }
        }
        System.out.println(index);
    }
}
