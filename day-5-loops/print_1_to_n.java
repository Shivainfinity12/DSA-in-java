import java.util.*;

public class print_1_to_n {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int number = sc.nextInt();
        int count = 1 ;
        
        while (count <= number) {
            System.out.println(count);
            count++;
        }
    }
}
