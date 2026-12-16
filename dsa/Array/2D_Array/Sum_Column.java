public class Sum_Column {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int columns = arr[0].length;

        for(int j=0;j<columns;j++) {

            int sum = 0;

            for(int i=0;i<arr.length;i++) {
                sum += arr[i][j];
            }

            System.out.println("Column ==> "+j+" Sum = "+sum);
        }
    }
}
