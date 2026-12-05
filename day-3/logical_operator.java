
public class logical_operator {
    public static void main(String args[]) {
        System.out.println("Logical &&");
        System.out.println((5>3) && (5>4));
        System.out.println((5<3) && (5>4));
        System.out.println((5>3) && (5<4));
        System.out.println((5<3) && (5<4));

        System.out.println("Logical ||");
        System.out.println((5>3) || (5>4));
        System.out.println((5<3) || (5>4));
        System.out.println((5>3) || (5<4));
        System.out.println((5<3) || (5<4));

        System.out.println("Logical !");
        System.out.println((5>3));
        System.out.println(!(5>3));
    }
}
