import java.util.HashMap;

public class Two_Sum2 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 11, 15};
        int target = 15;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++) {

            int needed = target - arr[i];

            if (map.containsKey(needed)) {
                System.out.println("["+map.get(needed)+" "+i+"]");
                return ;
            }
            map.put(arr[i], i);
        }
    }
}
