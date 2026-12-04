package mock_live_coding_practice.gpt;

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
        if (str == null) throw new IllegalArgumentException("String cannot be null"); //O(1)
        return new StringBuilder(str).reverse().toString().equals(str); //n + n + O(1) + n = n
                                                                            // Time Complexity: n |  Auxiliary Space Complexity: n
    }

    public static boolean isPalindromeWithTwoPointers(String str){
        if (str == null) throw new IllegalArgumentException("String cannot be null"); //O(1)
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - i - 1)) return false;
        }
        return true;
                                                                            // Time Complexity: n or n \ 2 or log^n  |  Auxiliary Space Complexity: O(1)
    }

    public static void main(String[] args) {
        System.out.println(isPalindromeWithStringBuilder("level"));
        System.out.println(isPalindromeWithStringBuilder("hello"));
        System.out.println(isPalindromeWithTwoPointers("level"));
        System.out.println(isPalindromeWithTwoPointers("hello"));
    }
}
