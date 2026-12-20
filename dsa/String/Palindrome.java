public class Palindrome {

    static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        str = str.toLowerCase();

        int left = 0;
        int right = str.length()-1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args) {
        String str = "Madan";

        System.out.println(isPalindrome(str));
        
    }
}
