public class Count_Vowel_Consonant {
    public static void main(String[] args) {
        
        String str = "My name is 01 Suraja Kumar Ray";

        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;

        str = str.toLowerCase();

        for(int i=0;i<str.length();i++) {

            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                if ("aeiou".indexOf(ch) != -1) {
                    vowels++;
                }
                else {
                    consonants++;
                }
            }
            else if (ch >= '0' && ch <='9') {
                digits++;
            }
            else if (ch == ' ') {
                spaces++;
            }
        }
        System.out.println("Vowels : "+vowels);
        System.out.println("Consonants : "+consonants);
        System.out.println("Digits : "+digits);
        System.out.println("Spaces : "+spaces);
    }
}
