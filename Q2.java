public class Q2 {

    public static int sumArray(int[] numbers, int n) {
        if (n == 0) return 0;
        return numbers[n - 1] + sumArray(numbers, n - 1);
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4};
        System.out.println(sumArray(numbers, numbers.length));
    }
}
