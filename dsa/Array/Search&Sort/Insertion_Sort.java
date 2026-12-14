// Insertion Sort builds a sorted portion of the array one element at a time.

import java.util.Arrays;

public class Insertion_Sort {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 2, 1};

        int n = arr.length;

        for(int i=1;i<n;i++) {   // Starts from 2 element and compare it with 1st element.
            int key = arr[i];

            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
       System.out.println(Arrays.toString(arr));
    }
}
