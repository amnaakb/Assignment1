import java.util.Scanner;

public class Q5 {

    public static void reverse(int n, Scanner sc) {
        if (n == 0) return;

        int num = sc.nextInt();
        reverse(n - 1, sc);
        System.out.print(num + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        reverse(n, sc);
    }
}