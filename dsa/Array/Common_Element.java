import java.util.HashSet;

public class Common_Element {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5};
        int[] arr2 = {3,4,5,6,7};

        HashSet<Integer> set = new HashSet<>();

        for(int num : arr1) {
            set.add(num);
        }

        HashSet<Integer> common = new HashSet<>();

        for(int com : arr2) {
            if (set.contains(com)) {
                common.add(com);
            }
        }
        System.out.println(common);
    }
}
