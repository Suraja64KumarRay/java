public class SecondLarge {
    public static void main(String[] args) {
        int[] arr = {12,93,54,76,87,98};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++) {
            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
            }
            else if (arr[i] > second && arr[i] != largest) {
                second = arr[i];
            }
        }
        if (second == Integer.MIN_VALUE) {
            System.out.println("SEcond largest does not exists.");
        }
        else {
            System.out.println("Second largest number is : "+second);
        }
    }
}
