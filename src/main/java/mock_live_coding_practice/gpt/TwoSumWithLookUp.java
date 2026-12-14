package mock_live_coding_practice.gpt;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class TwoSumWithLookUp {
    public static boolean hasPairWithSum(int[] arr, int target){
        if (arr == null || arr.length < 2) throw new IllegalArgumentException("Array can not be null ar have size less then 2");

        Set<Integer> set = new HashSet<>();

        for (Integer element : arr) {
            int complement = target - element;

            if(set.contains(complement)){
                return true;
            }
            set.add(element);
        }
        return false;
    }
    //My solution has an average time complexity of O(n) because I iterate through the array once, and HashSet lookup and insertion operations take O(1) time on average.
    //My solution has a linear auxiliary space complexity of O(n) because, in the worst case, I need to store all the elements of the input array in a HashSet.
    public static void main(String[] args) {
        //HappyPath
        System.out.println(hasPairWithSum(new int[]{1,3,4}, 4));
        System.out.println(hasPairWithSum(new int[]{1,3,4}, 7));
        System.out.println(hasPairWithSum(new int[]{-1,-3,-4}, -5));
        System.out.println(hasPairWithSum(new int[]{-1,3,-4}, -1));
        System.out.println(hasPairWithSum(new int[]{1,3,4}, 8));
        System.out.println(hasPairWithSum(new int[]{0,0}, 0));

        try {
            System.out.println(hasPairWithSum(null, 0));
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(hasPairWithSum(new int[]{},0));
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(hasPairWithSum(new int[]{0}, 0));
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
