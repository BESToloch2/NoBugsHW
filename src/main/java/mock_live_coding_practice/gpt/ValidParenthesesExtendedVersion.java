package mock_live_coding_practice.gpt;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParenthesesExtendedVersion {

    /*\Requirements: Each opening bracket must be closed by a matching closing bracket of the same type. Brackets must be closed in the correct order.

    input: String
    output: boolean

    \Examples
    "()" -> true
    "()[]{}" ->	true
    "{[()]}" ->	true
    "(]" ->	false

    \Clarifications and Constraints:
    null ->	IllegalArgumentException
    "" -> true

    Allowed characters: (), [], {}
    if string contains a non bracket character -> IllegalArgumentException

    \Algorithm:
    0.1 if string == null -> IllegalArgumentException
    for(...){
        if ("()[]{}".indexOf(element) == -1) {
            throw new IllegalArgumentException("Invalid character: " + element);
        }
        1. If the stack is empty and the current character is a closing bracket -> return false
        2.  if element is opening bracket of any type -> add it to a stack
        3. if element is closing bracket of a same typa as a top element of the stack -> delete top element of the stack : return false
     }
    4. if at the end our stack is not empty -> false : true

    \Dry Run
    "{[()]}" ->	true
    Iteration       Element     Stack
    1               {           {
    2               [           {[
    3               (           {[(
    4               )           {[
    5               ]           {
    6               }
    */

    public static boolean isParenthesesSequenceCorrectAdvanced(String str){
        // 0.1 if string == null -> IllegalArgumentException
        if (str == null) throw new IllegalArgumentException("String can not be null");
        Deque<Character> stack = new ArrayDeque<>();

        for ( Character c : str.toCharArray()){
            //if element is not an allowed character
            if ("()[]{}".indexOf(c) == -1) throw new IllegalArgumentException("Invalid character: " + c);
            // 1. If the stack is empty and the current character is a closing bracket -> return false
            //push(c)	Добавляет элемент на вершину	addFirst(c)
            if (stack.isEmpty() && (c == ')' || c == '}' || c == ']')) {
                return false;
            }
            //2.  if element is opening bracket of any type -> add it to a stack
            if (c == '(' || c == '{' || c == '['){
                stack.push(c);
                //3. if element is closing bracket of a same typa as a top element of the stack -> delete top element of the stack : return false
            } else if (c == ')' && stack.peek() == '(') {
                stack.pop();
            } else if (c == '}' && stack.peek() == '{'){
                stack.pop();
            }else if (c == ']' && stack.peek() == '['){
                stack.pop();
            }else {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isParenthesesSequenceCorrectAdvanced(""));
        System.out.println(isParenthesesSequenceCorrectAdvanced("()[]{}"));
        System.out.println(isParenthesesSequenceCorrectAdvanced("{[()]}"));
        System.out.println(isParenthesesSequenceCorrectAdvanced("[]({})"));
        System.out.println(isParenthesesSequenceCorrectAdvanced("}"));
        System.out.println(isParenthesesSequenceCorrectAdvanced("["));
        System.out.println(isParenthesesSequenceCorrectAdvanced("(]"));
        System.out.println(isParenthesesSequenceCorrectAdvanced("([)]"));
        System.out.println(isParenthesesSequenceCorrectAdvanced(")a"));
        try {
            System.out.println(isParenthesesSequenceCorrectAdvanced(null));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(isParenthesesSequenceCorrectAdvanced("12345"));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(isParenthesesSequenceCorrectAdvanced("AbC"));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(isParenthesesSequenceCorrectAdvanced("!@#$%^&*_+-="));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
