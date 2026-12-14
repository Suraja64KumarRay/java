public class Linear_Search {
    public static void main(String[] args) {
        int[] arr = {12,43,43,56,76,78};

        int target = 76;

        for(int i=0;i<arr.length;i++) {
            if (arr[i] == target) {
                System.out.println("Found at index : "+i);
                return ;
            }
        }
        System.out.println("Not found");
    }
}
