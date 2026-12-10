public class Separate_EvnOdd {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            if (arr[left] % 2 == 0) {
                left++;
            } else if (arr[right] % 2 != 0) {
                right--;
            } else {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

// public class Separate_EvnOdd {
// public static void main(String[] args) {
// int[] arr = {12,93,54,76,87,98};

// int[] even = new int[arr.length];
// int[] odd = new int[arr.length];

// int eIndex = 0;
// int oIndex = 0;

// for(int i=0;i<arr.length;i++) {
// if (arr[i] % 2 == 0) {
// even[eIndex++] = arr[i];
// }
// else {
// odd[oIndex++] = arr[i];
// }
// }

// System.out.println("Even numbers are : ");
// for(int i=0;i<eIndex;i++) {
// System.out.print(even[i]+" ");
// }

// System.out.println("\nOdd numbers are : ");
// for(int i=0;i<oIndex;i++) {
// System.out.print(odd[i]+" ");
// }
// }
// }
