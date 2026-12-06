

public class reverse_given_number {
    public static void main(String args[]) {
        int n = 10425;
        int rev = 0;
        int lastDigit;

        while (n>0) {
            lastDigit = n % 10;
            rev = rev * 10 + lastDigit;
            n = n / 10;
        }

        System.out.print(rev);
    }
    
}
