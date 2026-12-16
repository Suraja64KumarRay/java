public class Largest {
    public static void main(String[] args) {
        int[][] arr = {
                { 10, 25, 30 },
                { 45, 5, 60 },
                { 70, 15, 20 }
        };

        int max = arr[0][0];

        for(int i=0;i<arr.length;i++) {
            for(int j=0;j<arr.length;j++) {
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }

        System.out.println("Largest Element is : "+max);

    }
}
