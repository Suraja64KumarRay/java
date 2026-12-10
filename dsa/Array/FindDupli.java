import java.util.HashSet;

public class FindDupli {
    public static void main(String[] args) {
        int[] arr = {10,20,30,20,40,10,50};

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();

        for(int num : arr) {
            if (!seen.add(num)) {
                duplicate.add(num);
            }
        }
        System.out.println(duplicate);
    }
}