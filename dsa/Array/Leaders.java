// Problem: An element is called a leader if it is greater than or equal to every element to its right.
public class Leaders {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};

        for(int i=0;i<arr.length;i++) {

            boolean isLeader = true;

            for(int j=i+1;j<arr.length;j++) {
                if (arr[j] > arr[i]) {
                    isLeader = false;
                    break ;
                }
            }
            if (isLeader) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
