public class Upper_Triangle {

    static boolean isUpp(int[][] a) {
        int n = a.length;

        for(int i=1;i<n;i++) {
            for(int j=0;j<i;j++) {
                if (a[i][j] != 0) {
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int[][] a = {
            {1,2,3},
            {3,4,5},
            {6,8,9}
        };
        if (isUpp(a)) {
            System.out.println("Upper");
        }
        else {
            System.out.println("Nothing");
        }
    }
}
