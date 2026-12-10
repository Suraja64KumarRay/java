import java.util.Scanner;

public class K_Rotation {
    static void reverse(int[] arr, int start, int end) {
        while(start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rotation : ");
        int k = sc.nextInt();

        int[] arr = {1,2,3,4,5};

        int n = arr.length;

        k = k % n;

        reverse(arr, 0, k-1);
        reverse(arr, k, n-1);
        reverse(arr, 0, n-1);

        for(int num : arr) {
            System.out.print(num+" ");
        }
        sc.close();
    }
}

// What if we want to perform Right Rotation instead of Left Rotation?

// The difference is the order of reversal calls:
// reverse(arr, 0, n - 1);
// reverse(arr, 0, k - 1);
// reverse(arr, k, n - 1);

// Remember:
// - Left Rotation: Reverse first k, reverse remaining, reverse entire array.
// - Right Rotation: Reverse entire array, reverse first k, reverse remaining.