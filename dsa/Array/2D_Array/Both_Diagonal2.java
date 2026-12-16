public class Both_Diagonal2 {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = arr.length;

        int primary = 0;
        int secondary = 0;

        for(int i=0;i<n;i++) {
            primary += arr[i][i];

            secondary += arr[i][n-1-i];
        }

        int difference = Math.abs(primary - secondary);

        System.out.println("Difference is : "+difference);
    }
}
