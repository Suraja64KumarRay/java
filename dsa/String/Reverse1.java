import java.util.Scanner;

public class Reverse1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String : ");
        String str = sc.nextLine();

        String rts = "";

        for(int i=str.length()-1;i>=0;i--) {
            rts = rts + str.charAt(i);
        }

        System.out.println(rts);

    }
}
