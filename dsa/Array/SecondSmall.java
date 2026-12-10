public class SecondSmall {
    public static void main(String[] args) {
        int[] arr = {34,12,65,87,89,76,23};

        int small = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++) {
            if (arr[i] < small) {
                second = small;
                small = arr[i];
            }
            else if (arr[i] < second && arr[i] != small) {
                second = arr[i];
            }
        }
        if (second == Integer.MAX_VALUE) {
            System.out.println("Second smallest does not exists.");
        }
        else {
            System.out.println("Second smallest number is : "+second);
        }
    }
}
