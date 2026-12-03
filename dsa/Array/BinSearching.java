import java.util.Scanner;

public class BinSearching {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {10, 20, 30, 40, 50};   // must be sorted

        System.out.println("Enter key : ");
        int key = sc.nextInt();

        int index = -1;

        int low = 0;
        int high = arr.length-1;

        while (low <= high) {
            int mid = low + (high-low) / 2;

            if (arr[mid] == key) {
                index = mid;
                break;
            }
            else if (arr[mid] < key) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        if (index != -1) {
            System.out.println("Found at index : "+index);
        }
        else {
            System.out.println("Not Found.");
        }
        
        sc.close();
    }
}
