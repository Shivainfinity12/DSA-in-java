import java.util.*;

public class sum_of_input_a_and_b {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter inputs a and b");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = a + b;
        
        System.out.print("Sum of a and b is ");
        System.out.print(sum);
    }
    
}
