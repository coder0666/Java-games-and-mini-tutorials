import java.util.Scanner;

public class odd_sum_pair {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();

            boolean found = false;
            if ((A + B) % 2 == 1) found = true;
            if ((A + C) % 2 == 1) found = true;
            if ((B + C) % 2 == 1) found = true;

            if (found) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
}