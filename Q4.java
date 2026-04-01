public class Q4 {

    public static int sumPowers(int b, int n) {
        if (n == 0) return 1;
        return (int)Math.pow(b, n) + sumPowers(b, n - 1);
    }

    public static void main(String[] args) {
        System.out.println(sumPowers(4, 3));
    }
}