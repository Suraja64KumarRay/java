public class MissingNum {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,7,8};
        
        int n = 8;

        int expectedSum = n*(n+1) / 2;

        int actualSum = 0;

        for(int num : arr) {
            actualSum += num;
        }
        int missingNum = expectedSum - actualSum;

        System.out.println(missingNum);
    }
}