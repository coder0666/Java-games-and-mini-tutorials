import java.util.*;

public class prg2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a>0){
            System.out.println("its positive number:"+ a);
        }
        else if(a<0){
            System.out.println("its negative number:"+a);
        }
        else{
            System.out.println("it is zero:"+ a);
        }

     }
    
}
