import java.util.Scanner;

public class Q6 {

    public static void reverseStrings(int n, Scanner sc) {
        if (n == 0) return;

        String str = sc.nextLine();
        reverseStrings(n - 1, sc);
        System.out.println(str);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine(); // VERY IMPORTANT
        reverseStrings(n, sc);
    }
}