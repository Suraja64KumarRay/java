public class Merge {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4};
        int[] arr2 = {5,6,7,8};

        int n = arr1.length;
        int m = arr2.length;

        int[] result = new int[m+n];

        for(int i=0;i<n;i++) {
            result[i] = arr1[i];
        }

        for(int i=0;i<m;i++) {
            result[n+i] = arr2[i];
        }

        for(int num : result) {
            System.out.print(num+" ");
        }
    }
}
