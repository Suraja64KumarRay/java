// Subarray : A subarray contains continuous elements from the original array.
// Subsequence : A subsequence contains elements in their original relative order, but the elements do not need to be continuous.
// For an array of size n :-
//   Number of non-empty subarrays: ( n (n + 1) / 2 )
//   Number of subsequences: ( 2^n - 1 )
public class Max_SubArr_Sum {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int maxSum = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++) {

            int sum = 0;   // For every value of 'i' it resets to '0' .

            for(int j=i;j<arr.length;j++) {

                sum += arr[j];

                maxSum = Math.max(maxSum, sum);
            }
        }
        System.out.println("Maximum SubArray sum is : "+maxSum);
    }
}
