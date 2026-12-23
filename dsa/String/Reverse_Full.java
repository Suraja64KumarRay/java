public class Reverse_Full {
    public static void main(String[] args) {
        String str = "Java is powerful";

        StringBuilder result = new StringBuilder(str);

        result.reverse();

        System.out.println(result);
    }
}
