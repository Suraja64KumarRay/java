// The matrix equals its own transpose.
public class Symmetric {

    static boolean isSymme(int[][] a) {

        int n = a.length;

        for(int i=0;i<n;i++) {
            for(int j=i+1;j<n;j++) {
                if (a[i][j] != a[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] a = {
            {1,2},
            {2,5}
        };
        System.out.println(isSymme(a));
    }
}
