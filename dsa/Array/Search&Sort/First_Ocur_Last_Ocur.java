// Problem: Given a sorted array containing duplicate elements, find the first and last occurrence of a target.
public class First_Ocur_Last_Ocur {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 2, 3, 4, 5};

        int target = 5;

        int first = -1;
        int last = -1;

        for(int i=0;i<arr.length;i++) {
            if (arr[i] == target) {
                if (first == -1) {
                    first = i;
                }
                last = i;
            }
        }
        System.out.println("First Occurance : "+first);
        System.out.println("Last Occurance : "+last);
    }
}
