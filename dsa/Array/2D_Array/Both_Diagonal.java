public class Both_Diagonal {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = arr.length;
        int sum = 0;

        for(int i=0;i<n;i++) {

            sum += arr[i][i];

            sum += arr[i][n-1-i];
        }
        if (n % 2 != 0) {
            sum -= arr[n/2][n/2];
        }
        System.out.println("Both Diagonal Sum = "+sum);
    }
}
