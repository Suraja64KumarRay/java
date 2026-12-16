public class Primary_Diagonal {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int sum = 0;

        // Only one loop can do the same work of 2 loops (i & j)  as here i == j condition to be applied.
        
        for(int i=0;i<arr.length;i++) {
            sum += arr[i][i];
        }

        System.out.println("Sum of Primary Diagonal Elements : "+sum);

    }
}
