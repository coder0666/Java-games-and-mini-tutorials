import java.util.Scanner;
public class main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();  
        int y = sc.nextInt();
        int price = x*2;
        if (price<=y){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}