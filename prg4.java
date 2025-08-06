import java.util.*;
public class prg4 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        char c = sc.next().charAt(0);
        if(c=='a'|| c=='A'|| c=='e'|| c=='E'|| c=='i'|| c=='I'|| c=='o'||c=='O'||c=='u'||c=='u'){
            System.out.println("they are vowels");

        }
        else{
            System.out.println("they are consonants");
        }
    }
    
}
