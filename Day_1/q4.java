
import java.util.Scanner;

class q4 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid n");
        } else {
            double ans = 0;
            for (int i = 1; i <= n; i++) {
                ans = ans + (double)(1.0 / i);
            }
            System.out.println(ans);
        }

    }
}
