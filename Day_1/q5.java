
import java.util.Scanner;

 class q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Enter a number greater than 1");
            return;
        }

        System.out.print("Prime factors: ");

        for (int i = 2; i * i <= n; i++) {
            while (n % i == 0) {
                System.out.print(i + " ");
                n = n / i;
            }
        }

        if (n > 1) {
            System.out.print(n);
        }
    }
}
