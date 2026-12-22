
import java.util.Scanner;

class q9 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter alphabet");
        String a = sc.next();

        String b = "aeiou";
        char ch = Character.toLowerCase(a.charAt(0));
        if (ch < 'a' || ch > 'z') {
            System.out.println("Not an alphabet");
            return;
        }
        for (int i = 0; i < b.length(); i++) {
            char c = b.charAt(i);
            if (ch == c) {
                System.out.println(ch + " is a Vowel ");
                return;
            }
        }
        System.out.println(ch + " is a Consonant ");

    }
}
