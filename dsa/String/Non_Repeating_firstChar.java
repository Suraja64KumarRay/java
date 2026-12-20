import java.util.LinkedHashMap;
import java.util.Map;

public class Non_Repeating_firstChar {
    public static void main(String[] args) {
        String str = "suraasuraja";

        Map<Character,Integer> map = new LinkedHashMap<>();

        for(int i=0;i<str.length();i++) {

            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);

        }

        boolean found = false;

        for(int i=0;i<str.length();i++) {

            char ch = str.charAt(i);
            if (map.get(ch) == 1) {
                System.out.println("Fist non-repeating character : "+ch);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating character found.");
        }
    }
}
