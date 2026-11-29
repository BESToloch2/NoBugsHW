package mock_live_coding_practice.frequency_counter_nov28;
import java.util.Stack;
public class BalancedParentheses {
    /*Given: "()" -> true        "(()" -> false
    method takes only round brackets
    Algorithm:
    0.1. Check symbols in a string
    1.transform String into CharArray
    2. iterate through elements and add them in to Stack
    3.if next element is closing bracket -> delete top element \ else -> add open bracket on top of a stack
     * */
    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();


        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (stack.isEmpty() && c == ')') return false;

            if (c == ')') {
                stack.pop();
            } else {
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isBalanced("()"));
        System.out.println(isBalanced("(())"));
        System.out.println(isBalanced("()()"));
        System.out.println(isBalanced("(()"));
        System.out.println(isBalanced("())"));
        System.out.println(isBalanced(")("));
        System.out.println(isBalanced("((()))"));
        System.out.println(isBalanced(""));
    }
}
