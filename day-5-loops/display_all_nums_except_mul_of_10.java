import java.util.*;

public class display_all_nums_except_mul_of_10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Enter number : ");
            int num = sc.nextInt();
            if (num % 10 == 0) {
                continue;
            }
            System.out.println(num);

        } while (true);
    }
    
}
