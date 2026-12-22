
import java.util.Scanner;

class q6 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (b == 0) {
            System.out.println("division by zero not allowed");
        } else {
             System.out.println("Quotient: "+a/b);
             System.out.println("Remainder: "+a%b);

        }

    }
}
