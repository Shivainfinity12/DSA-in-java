import java.util.*;

public class product_of_input_a_and_b {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a and b ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int product = a * b;

        System.out.print("product of a and b is ");
        System.out.print(product);
    }
    
}
