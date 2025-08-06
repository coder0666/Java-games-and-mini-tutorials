public class prg10 {
    public static void main(String[] args) {
        int[] arr = {43, 33, 3, 99, 13};

        // Insertion Sort
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        System.out.println("Sorted array using Insertion Sort:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
} 