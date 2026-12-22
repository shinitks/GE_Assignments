
import java.util.Scanner;

class q7 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("a before swapping: " + a);
        System.out.println("b before swapping: " + b);

        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("a after swapping: " + a);
        System.out.println("b after swapping: " + b);

    }
}
