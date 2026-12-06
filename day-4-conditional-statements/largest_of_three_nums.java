public class largest_of_three_nums {
    public static void main(String args[]) {
        int a = 10, b = 15, c = 20;
        

        if (a>=b && a>=c) {
            System.out.println("A is greatest");
        } else if (b>=c) {
            System.out.println("B is greatest");
        } else {
            System.out.println("C is greatest");
        }
    }    
}
