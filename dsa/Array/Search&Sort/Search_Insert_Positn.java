// Problem: Given a sorted array and a target, return:
//        > The index if the target exists.
//        > Otherwise, the index where it should be inserted to maintain sorted order.
public class Search_Insert_Positn {

    static int searchInsert(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            else if (arr[mid] < target) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        int[] arr = {1,3,4,5};
        int target = 3;

        System.out.println(searchInsert(arr, target));
    }
}
