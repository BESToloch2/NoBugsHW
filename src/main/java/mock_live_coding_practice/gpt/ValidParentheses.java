package mock_live_coding_practice.gpt;

import java.util.Arrays;

public class ValidParentheses {
    /*\Requirements:
    input: String
    output: boolean
    Each opening bracket should have a closing bracket and follow sequence

    /Clarification & Constraints:
    String can have only "(" or ")"
    String can not be null -> IllegalArgument
    String can be empty -> true

    \Algorithm:
    1.if counter == 0 and element == ")" -> false
    2.take next element if it "(" ? counter++ : counter--
    3.at the end of a loop if counter == 0 ? true : false

    "())(" -> false
    Trace Table

    Index       Char        Counter
    0           (           1
    1           )           0
    2           )           -1
    3           (           0
    * */

    public static boolean isParenthesesSequenceCorrect(String str){
        if (str == null) throw new IllegalArgumentException("String can not be null");
        int counter = 0;

        for (int i = 0; i < str.length(); i++) {
            if(counter == 0 && str.charAt(i) == ')') return false;

            if (str.charAt(i) == '('){
                counter++;
            }else {
                counter--;
            }
        }
        return counter == 0;
    }
    //Time Complexity: O(n) Auxiliary Space Complexity: O(1)

    public static void main(String[] args) {
        System.out.println(isParenthesesSequenceCorrect("()"));
        System.out.println(isParenthesesSequenceCorrect("(())"));
        System.out.println(isParenthesesSequenceCorrect("()()"));
        System.out.println(isParenthesesSequenceCorrect("(())()"));
        System.out.println(isParenthesesSequenceCorrect(""));

        try {
            System.out.println(isParenthesesSequenceCorrect(null));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        System.out.println(isParenthesesSequenceCorrect(")"));
        System.out.println(isParenthesesSequenceCorrect("())"));
        System.out.println(isParenthesesSequenceCorrect("(()"));
        System.out.println(isParenthesesSequenceCorrect("())("));
    }
}
