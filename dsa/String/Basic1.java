import java.util.Scanner;

public class Basic1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age : ");
        int age = sc.nextInt();

        // If you call nextLine() right after reading a number (like nextInt() or nextDouble()), it will appear to skip your string input. This happens because nextInt() leaves the Enter key's newline character (\n) in the buffer, which nextLine() immediately consumes.

        sc.nextLine();

        System.out.println("Enter your name : ");
        String name = sc.nextLine();

        System.out.println("Enter your fav. color : ");
        String color = sc.next();

        System.out.println(age);
        System.out.println(name);
        System.out.println(color);


    }
}
