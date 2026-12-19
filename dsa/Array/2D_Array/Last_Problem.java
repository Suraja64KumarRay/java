public class Last_Problem {
 // ( Start DSA Preparation (1) ) =  ChatGPT
    static String search(int[][] arr, int target) {
        for(int i=0;i<arr.length;i++) {
            for(int j=0;j<arr[i].length;j++) {
                if (arr[i][j] == target) {
                    return "Element Found at row "+i+" , Column "+j;
                }
            }
        }
        return "Element not Found";
    }
    public static void main(String[] args) {
        int[][] arr = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };
        System.out.println(search(arr,30));
    }
}
