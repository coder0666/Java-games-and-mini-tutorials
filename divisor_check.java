import java.util.Scanner;

public class divisor_check {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt(); // Number of test cases
        while (T-- > 0) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            if (B != 0 && A % B == 0) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
        sc.close();
    }
}
