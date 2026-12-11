public class Max_SubArr_Sum2 {   // Kadane Algorithm
     // At every index, we have two choices:
    // 1. Start a new subarray from the current element.
   // 2. Extend the previous subarray by adding the current element.
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, 5, 4};

        int currSum = arr[0];
        int maxSum = arr[0];

        for(int i=1;i<arr.length;i++) {
            currSum = Math.max(arr[i], currSum + arr[i]);
            maxSum = Math.max(maxSum, currSum);
        }
        System.out.println("Maximum sub Array sum is : "+maxSum);
    }
}
