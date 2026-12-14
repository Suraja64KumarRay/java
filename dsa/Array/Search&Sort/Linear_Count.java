public class Linear_Count {
    public static void main(String[] args) {
        int[] arr = {1,3,3,5,2,45,1,5,2,1,1,2,5,43,3};
        int target = 11;

        int count = 0;

        for(int i=0;i<arr.length;i++) {
            if (arr[i] == target) {
                count++;
            }
        }
        System.out.println("Count of "+target+" is "+count);
    }
}
