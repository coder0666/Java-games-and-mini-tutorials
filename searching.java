public class searching {
    public static void main(String[] args) {
        int[] arr = {3, 13, 33, 43, 99}; // Array must be sorted for binary search
        int key = 43;
        int low = 0, high = arr.length - 1;
        boolean found = false;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == key) {
                System.out.println("Element " + key + " found at index " + mid);
                found = true;
                break;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else { 
                high = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Element " + key + " not found in the array.");
        }
    }
}