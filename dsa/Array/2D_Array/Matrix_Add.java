public class Matrix_Add {
    public static void main(String[] args) {
        int[][] a = {
            {1, 2},
            {3, 4}
        };

        int[][] b = {
            {5, 6},
            {7, 8}
        };

        int rows = a.length;
        int cols = a[0].length;

        int[][] c = new int[rows][cols];

        for(int i=0;i<rows;i++) {
            for(int j=0;j<cols;j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        for(int i=0;i<rows;i++) {
            for(int j=0;j<cols;j++) {
                System.out.print(c[i][j]+"   ");
            }
            System.out.println();
        }
    }
}
