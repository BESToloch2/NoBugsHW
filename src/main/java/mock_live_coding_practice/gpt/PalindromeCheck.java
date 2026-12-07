package mock_live_coding_practice.gpt;

import java.util.HashMap;
import java.util.Map;

public class PalindromeCheck {
    /*Requirement: Determine whether the input string is a palindrome.
    Input: String
    Output: boolean

    Constrains:
    null — недопустимый аргумент, выбрасываем IllegalArgumentException.
    Пустая строка — true.
    Регистр учитывается (case-sensitive).
    Пробелы и специальные символы учитываются.
    Допускаются любые ASCII-символы.
    Встроенные методы использовать разрешено.
    Строгих ограничений по дополнительной памяти нет.

    *Dry Run: "level" -> "level" -> true |  "hello" -> "olleh" -> false
    *
    *Develop solution:
    * 1)StringBuilder.reverse()
    * 2)Two pointers
        3) new char[] toString

     Testing:
        "level" -> true
        "hello" -> false
        null -> IllegalArgumentException
        "" -> true
        "LeVel" -> false
        " level!" -> false
        "  le%vel  " -> false
        "  l e   vel  " -> false
        "a" -> true	Минимальная непустая строка
        "aa" -> true	Минимальная чётная длина
        "ab" -> false	Минимальная чётная длина, непалиндром
        "abba" -> true	Палиндром чётной длины
        " level " -> true	Симметричные пробелы
        "le%vel" -> false	Несимметричный спецсимвол
        "le%el" -> true	Спецсимвол в центре
        "12321" -> true	Цифры внутри строки

     Time Complexity and Auxiliary Space Complexity
      isPalindromeWithStringBuilder  ->  Time Complexity: n |  Auxiliary Space Complexity: n
      isPalindromeWithTwoPointers    ->  Time Complexity: n |  Auxiliary Space Complexity: O(1)
    */

    public static boolean isPalindromeWithStringBuilder(String str){
        if (str == null) throw new IllegalArgumentException("String can not be null"); //O(1)
        return new StringBuilder(str).reverse().toString().equals(str); //n + n + O(1) + n = n
        // Time Complexity: n |  Auxiliary Space Complexity: n
    }

    public static boolean isPalindromeWithTwoPointers(String str){
        if (str == null) throw new IllegalArgumentException("String can not be null"); //O(1)
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - i - 1)) return false;
        }
        return true;
        // Time Complexity: n or n \ 2 or log^n  |  Auxiliary Space Complexity: O(1)
    }

    public static void main(String[] args) {

        Map<String, Boolean> strings = new HashMap<>();
        // Basic test cases
        strings.put("level", true);       // Odd-length palindrome
        strings.put("hello", false);      // Non-palindrome
        strings.put("racecar", true);     // Longer palindrome
        strings.put("abba", true);        // Even-length palindrome
        strings.put("abca", false);       // Mismatch inside the string

// Boundary values
        strings.put("", true);            // Empty string
        strings.put("a", true);           // Single character
        strings.put("aa", true);          // Two identical characters
        strings.put("ab", false);         // Two different characters

// Case sensitivity
        strings.put("LeVel", false);      // Different letter cases
        strings.put("LEVEL", true);       // Uppercase palindrome

// Whitespace
        strings.put(" level ", true);     // Symmetric spaces
        strings.put("level ", false);     // Asymmetric space
        strings.put("l e v e l", true);   // Symmetric internal spaces
        strings.put("l e   vel", false);  // Asymmetric internal spaces
        strings.put("   ", true);         // Whitespace-only string

// Special characters
        strings.put(" level!", false);    // Different outer characters
        strings.put("le%vel", false);     // Asymmetric special character
        strings.put("le%el", true);       // Special character in the center
        strings.put("!level!", true);     // Symmetric special characters
        strings.put("!@!", true);         // Special characters only

// Numeric characters
        strings.put("12321", true);       // Numeric palindrome
        strings.put("12345", false);      // Numeric non-palindrome

// ASCII whitespace characters
        strings.put("a\tb\ta", true);     // Symmetric tab characters
        strings.put("a\nb\na", true);     // Symmetric newline characters

        strings.forEach((input, expected) -> {
            try {
                boolean actual = isPalindromeWithTwoPointers(input);
                if (actual != expected) throw new RuntimeException("Method isPalindromeWithTwoPointers: Input (" + input + ") Actual result (" + actual + ") does not match expected (" + expected + ")");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }

            try{boolean actual = isPalindromeWithStringBuilder(input);
                if (actual != expected) throw new RuntimeException("Method isPalindromeWithStringBuilder: Input (\" + input + \") Actual result (" + actual + ") does not match expected (" + expected + ")");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        });
        try {
            System.out.println(isPalindromeWithTwoPointers(null));
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(isPalindromeWithStringBuilder(null));
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
