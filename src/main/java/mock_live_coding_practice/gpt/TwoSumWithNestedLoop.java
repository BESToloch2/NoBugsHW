package mock_live_coding_practice.gpt;

import java.util.*;

public class TwoSumWithNestedLoop {
    /*Requirements: Find two elements whose sum equals target and return their indices
    input: int[], int target
    output: int[index1, index2]

    \Constrains and Clarification:
    1.Can not use same element twice
    2.Array can not be null -> throw IllegalArgumentException
    3.Array can not be empty -> throw IllegalArgumentException
    4.Array can not contain only 1 element -> throw IllegalArgumentException
    5.Array can store negative numbers
    6.Array can store 0
    7.If no valid pair found return null
    8.If multiple valid pairs exists, return any valid pair

    \Examples:
    Input: [2, 7, 11, 15], target = 9
    Output: [0, 1]

    Input: [3, 2, 4], target = 6
    Output: [1, 2]

    Input: [3, 3], target = 6
    Output: [0, 1]

    \Algorithm:
    int sum = 0;
    int firstIndex = 0;
    int secondIndex = 1;

    for(int i = 0; i < arr.length - 1; i++){
        for(int j = i + 1; j < arr.length; j++){
        }
    }

    1.take first element and save it as a firstIndex
    2.take next element(nextIndex = firstIndex+1) sum it with first element
    3.if sum of elements == target -> return new int[firstIndex, nextIndex]
    4.if sum of pairs of elements != target -> firstIndex+1
    5.if all sums of all pairs != target -> return null
    * */

    //Implementation:

    public static int[] findIndexes(int[] arr, int target){
        if (arr == null || arr.length < 2) throw new IllegalArgumentException("Array can not be null ar have size less then 2");

        for (int i = 0; i < arr.length - 1; i++){
            for (int j = i + 1; j < arr.length; j++){
                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return null ;
    }
    //Complexity & Optimization:
    //My solution has an average time complexity of O(n²) (Big O of n squared) because it uses two nested loops to check all possible pairs of elements.
    //My solution has O(1) auxiliary space complexity because it uses a fixed number of variables, regardless of the input size.
    //Запомни выражение regardless of the input size — независимо от размера входных данных.

    public static void main(String[] args) {
        //Happy Path:
        System.out.println(Arrays.toString(findIndexes(new int[]{2, 7, 11, 15}, 9)));
        System.out.println(Arrays.toString(findIndexes(new int[]{3, 2, 4}, 6)));
        System.out.println(Arrays.toString(findIndexes(new int[]{3, 3}, 6)));
        System.out.println(Arrays.toString(findIndexes(new int[]{3, 5, 2}, 6)));
        System.out.println(Arrays.toString(findIndexes(new int[]{0, 0}, 0)));
        System.out.println(Arrays.toString(findIndexes(new int[]{-5, 3, 8}, 3)));
        System.out.println(Arrays.toString(findIndexes(new int[]{3, 1, 2}, 6)));



        //Negative Cases:
        try {
            System.out.println(Arrays.toString(findIndexes(null, 0)));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(Arrays.toString(findIndexes(new int[]{}, 0)));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(Arrays.toString(findIndexes(new int[]{0}, 0)));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        //Edge Cases:
        //negative numbers
        System.out.println(Arrays.toString(findIndexes(new int[]{-2, -7, -11, -15}, -9)));
        //two valid pairs
        System.out.println(Arrays.toString(findIndexes(new int[]{2, 7, 11, 8, 1, 15}, 9)));
        //

    }
}
