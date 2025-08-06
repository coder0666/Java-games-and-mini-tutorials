public class prg7 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        for (int i = 0; i < arr.length; i++) {
            System.out.print("\n" + arr[i]);
            if(arr[i] % 2 == 0) {
                System.out.print(" is even");
            } else {
                System.out.print(" is odd");
            }
        }
        System.out.println(); 
    }
}