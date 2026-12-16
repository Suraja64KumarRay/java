public class Row_Column_Traversal {

    static void row_Traverse(int[][] arr) {
       
        System.out.println("Row-Wise Traversal :- ");
        for(int i=0;i<arr.length;i++) {
            for(int j=0;j<arr[i].length;j++) {
                System.out.print(arr[i][j]+" ");
            }
        }
        System.out.println();
    }

    static void col_Traversal(int[][] arr) {
        
        int cols=arr[0].length;

        System.out.println("Column-Wise Traversal :- ");
        for(int j=0;j<cols;j++) {
            for(int i=0;i<arr.length;i++) {
                System.out.print(arr[i][j]+" ");
            }
        }

    }
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        row_Traverse(arr);
        col_Traversal(arr);
    }
}
