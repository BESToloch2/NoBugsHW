package mock_live_coding_practice.nobugs;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class FindNonDuplicatesNumbers {

    public static int findNonDuplicate(int[] arr){
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : arr){
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }


        return
    }
}
