public class Reverse11 {
    public static void main(String[] args) {
        int[] arr = {34,54,76,5,23,12};

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        System.out.print("[ ");
        for(int n:arr) {
            System.out.print(n+" ");
        }
        System.out.print("]");
    }
}
