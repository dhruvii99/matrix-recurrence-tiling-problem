import java.util.Scanner;

public class TilingProblem {

    // matrix multiplication
    static long[][] matrixMultiply(long[][] a, long[][] b) {

        long[][] ans = new long[2][2];

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                for(int k = 0; k < 2; k++) {
                    ans[i][j] = ans[i][j] + (a[i][k] * b[k][j]);
                }
            }
        }

        return ans;
    }

    // to find matrix power
    static long[][] matrixPower(long[][] mat, int n) {

        long[][] result = {
                {1, 0},
                {0, 1}
        };

        while(n > 0) {

            if(n % 2 == 1) {
                result = matrixMultiply(result, mat);
            }

            mat = matrixMultiply(mat, mat);
            n = n / 2;
        }

        return result;
    }

    // function to count total ways
    static long countWays(int n) {

        if(n == 1)
            return 1;

        if(n == 2)
            return 3;

        // constant matrix
        long[][] mat = {
                {1, 2},
                {1, 0}
        };

        long[][] res = matrixPower(mat, n - 2);

        long f1 = 1;
        long f2 = 3;

        long ans = (res[0][0] * f2) + (res[0][1] * f1);

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of N: ");
        int n = sc.nextInt();

        long ways = countWays(n);

        System.out.println("Total number of ways = " + ways);

        sc.close();
    }
}