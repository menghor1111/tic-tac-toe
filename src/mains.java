public class mains {
    public static void findDuplicate(int[] arr) {
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println("Duplicate element: " + arr[i]);
                    found = true;
                    return; // stop after finding one duplicate
                }
            }
        }

        if (!found) {
            System.out.println("No duplicate found");
        }
    }
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 2, 3, 7};
        findDuplicate(arr);
    }
}
