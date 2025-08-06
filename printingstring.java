public class printingstring {
    public static void main(String[] args) {
        String str = "hash";
        System.out.println("Printing string using indexes:");
        for (int i = 0; i < str.length(); i++) {
            System.out.println("Index " + i + ": " + str.charAt(i));
        }
    }
} 