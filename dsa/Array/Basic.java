import java.util.Scanner;

public class Basic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements : ");
        for(int i=0;i<n;i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The elements are : ");
        for(int j=0;j<n;j++) {
            System.out.println(arr[j]);
        }























        // int[] arr = {23,3,5,56,67,8};
        // System.out.println(arr[2]);

        // int[] arr2 = new int[5];

        // System.out.println(arr.length);

        // System.out.println("Array elements are : ");
        // for(int i=0;i<arr.length;i++) {
        //     System.out.println(arr[i]);
        // }
    }
}