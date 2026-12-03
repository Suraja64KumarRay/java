import java.util.Scanner;

public class Deletion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {12,34,56,78,90};

        System.out.println("Enter Position : ");
        int position = sc.nextInt();

        for(int i=position;i<arr.length-1;i++) {
            arr[i] = arr[i+1];
        }

        for(int i=0;i<arr.length-1;i++) {
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
