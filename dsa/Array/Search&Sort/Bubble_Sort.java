// Bubble Sort repeatedly compares adjacent elements and swaps them if they are in the wrong order.
// The largest element gradually moves towards the end in every pass.

import java.util.Arrays;

public class Bubble_Sort {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 2, 1};

        int n = arr.length;

        for(int i=0;i<n-1;i++) {

            for(int j=0;j<n-1;j++) {

                if (arr[j] > arr[j+1]) {

                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
