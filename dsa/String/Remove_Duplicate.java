import java.util.LinkedHashSet;
import java.util.Set;

public class Remove_Duplicate {
    public static void main(String[] args) {
        String str = "aaassvffeevgbgregtrbrbbrnrgdcccfwfjn";

        Set<Character> set = new LinkedHashSet<>();

        for(int i=0;i<str.length();i++) {

            char ch = str.charAt(i);
            set.add(ch);

        }
        StringBuilder sb = new StringBuilder();

        for(char ch : set) {
            sb.append(ch);
        }

        System.out.println("Original String : "+str);
        System.out.println("After removal of duplicate : "+sb);

    }
}
