import java.util.LinkedHashMap;
import java.util.Map;

public class Frequency {
    public static void main(String[] args) {
        String str = "programming";

        Map<Character,Integer> map  = new LinkedHashMap<>();

        for(int i=0;i<str.length();i++) {

            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);

        }

        System.out.println("Character Frequency : ");

        // for(Map.Entry<Character,Integer> entry : map.entrySet()) {
        //     System.out.println(entry.getKey()+" = "+entry.getValue());
        // }
        System.out.println(map);

    }
}
