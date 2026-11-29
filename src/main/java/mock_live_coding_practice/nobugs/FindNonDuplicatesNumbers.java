package mock_live_coding_practice.nobugs;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

public class FindNonDuplicatesNumbers {

    public static int findNonDuplicate(int[] arr){
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : arr){
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }

        Optional<Map.Entry<Integer, Integer>> filtered = freq.entrySet().stream()
                .filter(e -> e.getValue().equals(1)).findFirst();

            return filtered.map(Map.Entry::getKey).orElse(-1);
    }


    public static void main(String[] args) {
        System.out.println(findNonDuplicate(new int[] {1,2,1,4,5,4,5})); // -> 2
        System.out.println(findNonDuplicate(new int[] {1,2,1,4,5,4,5,2})); // -> -1
        System.out.println(findNonDuplicate(new int[] {5})); // -> 5
        System.out.println(findNonDuplicate(new int[] {1,1})); // -> -1
        System.out.println(findNonDuplicate(new int[] {})); // -> -1
    }
}
