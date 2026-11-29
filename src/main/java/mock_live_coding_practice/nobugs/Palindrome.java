package mock_live_coding_practice.nobugs;

public class Palindrome {

    public static boolean isPalindrome(String s){
        String clean = s.replaceAll("[^A-Za-z]", "");
        return clean.equalsIgnoreCase(new StringBuilder(clean).reverse().toString());
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("Hello World!"));
        System.out.println(isPalindrome("Gag gag!"));
    }
}
