public class Square_Root {

    static int sqrt(int n) {

        int answer = 0;

        for(int i=1;i<n/i;i++) {
            answer = i;
        }

        return answer;
    }
    public static void main(String[] args) {
        System.out.println(sqrt(3));
    }
}
