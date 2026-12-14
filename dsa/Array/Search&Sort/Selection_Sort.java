// Selection Sort repeatedly finds the smallest element from the unsorted portion and places it at the beginning.

import java.util.Arrays;

public class Selection_Sort {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 2, 1};

        int n = arr.length;

        for(int i=0;i<n-1;i++) {
            int miIndex = i;

            for(int j=i+1;j<n;j++) {
                if (arr[j] < arr[miIndex]) {
                    miIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[miIndex];
            arr[miIndex] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
