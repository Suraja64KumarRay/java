public class Matrix_Multi {
    public static void main(String[] args) {
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] b = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        int rowA = a.length;
        int colA = a[0].length;

        int rowB = b.length;
        int colB = b[0].length;

        if (colA != rowB) {
            System.out.println("Matrix Multiplication not possible.");
        }

        int[][] c = new int[rowA][colB];

        for(int i=0;i<rowA;i++) {
            for(int j=0;j<colB;j++) {
                for(int k=0;k<colA;k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        System.out.println("Matrix multiplication is : ");
        for(int i=0;i<rowA;i++) {
            for(int j=0;j<colB;j++) {
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }

    }
}
