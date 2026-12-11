// Original:  2   4   6   8   10
// Prefix:    2   6  12  20   30
public class PreFix_Sum {
    public static void main(String[] args) {

        int[] arr = {2,4,6,8,10};
        int n = arr.length;

        int[] prefix = new int[n];

        prefix[0] = arr[0];

        for(int i=1;i<n;i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // for(int i=0;i<n;i++) {
        //     System.out.print(arr[i]+" ");    // Original Array
        // }

        // System.out.println();

        // for(int i=0;i<n;i++) {
        //     System.out.print(prefix[i]+" ");   // Prefix Array
        // }

        // System.out.println();

        int left = 2;
        int right = 4;

        int sum;

        if (left == 0) {
            sum = prefix[right];
        }
        else {
            sum = prefix[right] - prefix[left - 1];
        }
        System.out.println("Prefix Sum : "+sum);
    }
}
