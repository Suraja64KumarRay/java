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
