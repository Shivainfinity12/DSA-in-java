import java.util.*;

public class sum_of_first_n_natural_number {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int number = sc.nextInt();
        int sum = 0;
        int count = 1;
        while (count <= number) {
            sum += count;
            count++;
        }
        System.out.print("Sum of first " + number + " natural number is : " + sum);
    }
    
}
