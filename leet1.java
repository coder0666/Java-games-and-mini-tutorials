public class leet1 {
    public static void main(String[] args) {
        int arr[] = {1, 1, 0, 1, 1, 1, 1}; // Fixed array initialization
        int count = 0;
        int max = 0;

        for (int num : arr) { // Changed 'nums' to 'arr'
            if (num == 1) {
                count++;
                if (count > max) {
                    max = count;
                }
            } else {
                count = 0;
            }
        }

        System.out.println(max); // Output: 4
    }
}
