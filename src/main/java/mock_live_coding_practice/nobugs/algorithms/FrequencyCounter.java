package mock_live_coding_practice.nobugs.algorithms;

import java.util.*;

public class FrequencyCounter {

    public static Optional<Map.Entry<String, Integer>> freqCounter(List<String> countries){
        HashMap<String, Integer> result = new HashMap();
        for (String country : countries){
            result.put(country, result.getOrDefault(country, 0) + 1);
        }
        return result.entrySet().stream().max(Comparator.comparing(Map.Entry::getValue));
    }

    public static void main(String[] args) {
        List<String> countries = List.of("country1", "country1", "country2", "country2", "country2");

        System.out.println(freqCounter(countries));
    }

}
