import java.util.*;

public class enter_till_multiple_of_10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        // int num;

        // for (int i = 1; i > 0; i++) {
        //     System.out.print("Enter number : ");
        //     num = sc.nextInt();
        //     if (num % 10 == 0) {
        //         System.out.println("You entered Multiple of 10");
        //         break;
        //     }

        // }
        
        do {
            System.out.print("Enter number : ");
            int num = sc.nextInt();
            if (num % 10 == 0) {
                System.out.println("You entered Multiple of 10");
                break;
            }
        } while (true);
    }
    
}
