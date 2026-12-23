import java.util.LinkedHashMap;
import java.util.Map;

public class Most_Freq_Character {
    public static void main(String[] args) {
        String str = "programming";

        Map<Character,Integer> map = new LinkedHashMap<>();

        for(char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        char result = '\0';
        int maxFrequency = 0;

        for(Map.Entry<Character,Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxFrequency) {
                maxFrequency = entry.getValue();
                result = entry.getKey();
            }
        }

        System.out.println("Most frequent character: " + result);
        System.out.println("Frequency: " + maxFrequency);
        
    }
}
