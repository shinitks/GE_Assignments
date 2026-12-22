
import java.util.Scanner;

class q10 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if (a > b) {
            if (a > c) {
                System.out.println("largest number: " + a);
            } else {
                System.out.println("largest number: " + c);

            }
        } else {
            if (b > c) {
                System.out.println("largest number: " + b);
            } else {
                System.out.println("largest number: " + c);

            }
        }

    }
}
