
import java.util.Scanner;

class q3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");
        int n = sc.nextInt();
        if (n <0 || n >=31) {
            System.out.println("Invalid n");
        } else {
            int value=1;
            for(int i=0;i<=n;i++){
                System.out.println(value);
                value=value*2;
            }
        }
        

    }
}
