public class Q7 {

    static int[][] matrix;
    static int count = 1;

    public static void spiral(int top, int bottom, int left, int right) {
        if (top > bottom || left > right) return;

        for (int i = left; i <= right; i++) matrix[top][i] = count++;
        for (int i = top + 1; i <= bottom; i++) matrix[i][right] = count++;

        if (top < bottom)
            for (int i = right - 1; i >= left; i--) matrix[bottom][i] = count++;

        if (left < right)
            for (int i = bottom - 1; i > top; i--) matrix[i][left] = count++;

        spiral(top + 1, bottom - 1, left + 1, right - 1);
    }

    public static void main(String[] args) {
        int n = 3; // you can change this
        matrix = new int[n][n];

        spiral(0, n - 1, 0, n - 1);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}

