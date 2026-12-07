import java.util.*;

public class function_code {

    public static void printHelloWorld() {
        System.out.println("Hello World");
    }

    public static int calculateSum(int num1, int num2) {  // parameters or formal parameters
        int sum = num1 + num2;
        return sum;
    }

    public static void swap(int a, int b) {
        // swap
        int temp = a;
        a = b;
        b = temp;
    }

    public static int multiply(int a, int b) {
        int multiply = a * b;
        return multiply;
    }

    public static int factorial(int n) {
        int f = 1;

        for (int i=1; i<=n; i++) {
            f = f * i;
        }

        return f;  // factorial of n
    }

    public static int binomialCoefficient(int n, int r) {
        int n_factorial = factorial(n);
        int r_factorial = factorial(r);
        int nmr_factorial = factorial(n-r);

        int ncr = n_factorial/(r_factorial * nmr_factorial);

        return ncr;
    }

    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static int sum(int a, int b, int c, int d) {
        return a + b + c + d;
    }
    public static float sum(float a, float b, float c, float d) {
        return a + b + c + d;
    }

    public static void binToDec(int binNum) {
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;

        while (binNum > 0) {
            int lastDigit = binNum % 10;
            decNum = decNum + (lastDigit * (int)Math.pow(2,pow));

            pow++;
            binNum = binNum/10;
        }

        System.out.println("decimal of " + myNum + " = " + decNum);

    }

    public static void decToBin(int n) {
        int myNum = n;
        int pow = 0;
        int binNum = 0;

        while (n > 0) {
            int rem = n % 2;
            binNum = binNum + (rem * (int)Math.pow(10,pow));
            pow++;
            n = n/2;
        }

        System.out.println("binary form of " + myNum + " = " + binNum);
    }
    public static void main(String args[]) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter numbers");
        // int a = sc.nextInt();
        // int b = sc.nextInt();

        // int sum = calculateSum(a,b);   // arguments
        // System.out.println("Sum is : " + sum);

        // int a = 3;
        // int b = 5;
        // int prod = multiply(a,b);
        // System.out.println("a * b = " + prod);
        // prod = multiply(10, 20);
        // System.out.println("a * b = " + prod);

        // System.out.println(factorial(4));

        // System.out.println(binomialCoefficient(5,2));

        // System.out.println(sum(3,5,2,3));
        // System.out.println(sum(5.2f,2.8f,1.3f,3.7f));
        
        // binToDec(111);

        decToBin(7);

        

    }
    
}
