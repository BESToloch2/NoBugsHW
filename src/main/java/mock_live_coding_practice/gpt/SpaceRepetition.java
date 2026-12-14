package mock_live_coding_practice.gpt;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SpaceRepetition {
    /*
    Requirements: return indices of two elements whose sum equals target
    Input: int[] array, int target
    Output: int[index1,index2]

    \Constrains and Clarification:
    1.Can not use same element twice
    2.Time Complexity O(n)
    3.Array must contain at least two elements -> IllegalArgument
    4.If desired pair not present -> return null

    \Algorithm:
    I create a HashMap to store previously seen elements
    I will iterate through array
    I find complement by formula(complement = target - array[i])
    If hashMap does not contain complement -> map.put(element, array[i])  :  return new int[]{map.get(complement), i];
    if desired pair does not exist return null

    \DryRun

    Iteration   array[i]    complement      isHashMapContainComplement      hashMapState
    0           4           11-4=7         false                           4 - 0
    1           9           11-9=2          false                           4 - 0, 9 - 1
    2           2           11-2=9          true
    3           7
    return new int[]{1, 2}

    \Examples:
    Input array	        Target	Expected result
    [4, 9, 2, 7]	    11	    [0, 3] или [1, 2]
    [8, -3, 6, 1]	    5	    [0, 1]
    [6, 6]	            12	    [0, 1]
    [4, 7, 9]	        8	    null
    * */

    //Implementation
    private static int[] findPairIndices(int[] array, int target){
        if (array == null || array.length < 2) throw new IllegalArgumentException("Array can not be null or empty");
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < array.length; i++) {
            int complement = target - array[i];

            if (!map.containsKey(complement)){
                map.put(array[i], i);
            }else return new int[]{map.get(complement), i};
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(findPairIndices(new int[]{4, 9, 2, 7}, 11)));
        System.out.println(Arrays.toString(findPairIndices(new int[]{8, -3, 6, 1}, 5)));
        System.out.println(Arrays.toString(findPairIndices(new int[]{6,6}, 12)));
        System.out.println(Arrays.toString(findPairIndices(new int[]{4, 7, 9}, 8)));
        System.out.println(Arrays.toString(findPairIndices(new int[]{0,0}, 0)));

        try {
            System.out.println(Arrays.toString(findPairIndices(null, 8)));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(Arrays.toString(findPairIndices(new int[]{}, 8)));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(Arrays.toString(findPairIndices(new int[]{1}, 8)));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
