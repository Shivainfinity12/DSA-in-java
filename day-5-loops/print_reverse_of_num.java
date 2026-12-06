

public class print_reverse_of_num {
    public static void main(String args[]) {
        int n = 35935;

        while (n>0) {
            int lastDigit = n%10;
            System.out.print(lastDigit);
            n = n / 10;
        }
    }
    
}
