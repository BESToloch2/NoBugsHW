package mock_live_coding_practice.nobugs;

import java.util.LinkedHashMap;
import java.util.Map;

public class OperationsWithStrings {

    public static String returnReversedString(String input){
        String[] words = input.trim().replaceAll("\\s+", " ").split(" ");
        StringBuilder sb= new StringBuilder();
        for(int i = words.length-1; i >= 0; i--){
            if (i == 0){ sb.append(words[i]);
            }else {
                sb.append(words[i]).append(" ");
            }
        }
        return sb.toString();
    }

    public static Map<Character, Integer> frequencyOfChars(String input){
        Map<Character, Integer> freq = new LinkedHashMap<>();
        char[] chars = input.toLowerCase().toCharArray();

        for (Character c : chars){
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        return freq;
    }


    public static void main(String[] args) {
        System.out.println(returnReversedString(" I love Java          "));
        System.out.println(returnReversedString("  I love     Java "));

        System.out.println(frequencyOfChars("JAva"));
        System.out.println(frequencyOfChars("asfkj141n"));
        System.out.println(frequencyOfChars("aaaaaa"));
        System.out.println(frequencyOfChars("1a*D?"));
    }
}
