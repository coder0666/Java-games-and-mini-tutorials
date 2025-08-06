import java.util.Scanner;
public class area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the rectangle: ");
        int length = sc.nextInt();
        System.out.print("Enter the width of the rectangle: ");
        int width = sc.nextInt();
        System.out.println("side of square");
        int side = sc.nextInt();
        
        int area = length * width; 
        int areaSquare = side * side;
        if(area== areaSquare) {
            System.out.println("The area of the rectangle is equal to the area of the square.");
        } else {
            System.out.println("The area of the rectangle is not equal to the area of the square.");
        }

        
    }
}
