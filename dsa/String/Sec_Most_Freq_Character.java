import java.util.LinkedHashMap;
import java.util.Map;

public class Sec_Most_Freq_Character {
    public static void main(String[] args) {
        String str = "aabbcccdddd";

        Map<Character, Integer> map = new LinkedHashMap<>();

        for(char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        int first =  0;
        int second = 0;

        char firstChar = '\0';
        char secondChar = '\0';

        for(Map.Entry<Character,Integer> entry : map.entrySet()) {

            int frequency = entry.getValue();

            if (frequency > first) {
                second = first;
                secondChar = firstChar;

                first = frequency;
                firstChar = entry.getKey();

            }
            else if (frequency > second && frequency < first) {

                second = frequency;
                secondChar = entry.getKey();

            }
        }
        if (second == 0) {
            System.out.println("Not found.");
        }
        else {
            System.out.println(secondChar);
            System.out.println(second);
        }
    }
}
