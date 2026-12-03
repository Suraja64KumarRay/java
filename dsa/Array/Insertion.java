import java.util.Scanner;

public class Insertion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {12,34,56,78,90};

        System.out.println("Enter Position : ");
        int position = sc.nextInt();

        System.out.println("Enter Value : ");
        int value = sc.nextInt();

        for(int i=arr.length-1;i>position;i--) {
            arr[i] = arr[i-1];
        }
        arr[position] = value;

        for(int n:arr) {
            System.out.print(n+" ");
        }

        sc.close();
    }
}
