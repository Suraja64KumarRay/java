public class Equal_Matrix {

    static boolean isEqual(int[][] a, int[][] b) {

        if (a.length != b.length) {
            return false;
        }

        for(int i=0;i<a.length;i++) {
            if (a[i].length != b[i].length) {
                return false;
            }
            for(int j=0;j<a[i].length;j++) {
                if (a[i][j] != b[i][j]) {
                    return false;
                }
            }
        }
        
        return true;
    }

    public static void main(String[] args) {
        int[][] a = {
            {1,2},
            {3,4}
        };
        int[][] b = {
            {1,2},
            {3,5}
        };
        if (isEqual(a, b)) {
            System.out.println("Matrices are equal.");
        }
        else {
            System.out.println("Matrices are not euqal.");
        }
    }
}
