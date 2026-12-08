package mock_live_coding_practice.nobugs;

import java.util.Arrays;

public class LongestSubarrayWithSumAtMostK {
    /*
    \Requirements: find maximum length of a contiguous subarray whose sum is less then or equal to k

    Input: An array of positive integers (nums). A positive integer (k).
    Output: An integer representing the maximum length of a valid subarray.

    \Constraints:
    - Использовать Sliding Window.
    - Time Complexity — O(n).
    - Auxiliary Space Complexity — O(1).
    - Не изменять исходный массив.
    - Вернуть 0, если подходящего подмассива нет.

    \Examples:
    nums	                k	    Expected
    [2, 1, 3, 2, 1, 1, 4]	6	    3
    [1, 2, 1, 1, 5]	        5	    4
    [1, 1, 1, 1]	        3	    3
    [5, 6, 7]	            3	    0
    [1, 2, 3]	            10	    3
    []	                    5	    0
    [3]	                    3	    1

    \Algorithm:
    1. Initialize sum = 0.
    2. Initialize maxLength = 0.
    3. Initialize left = 0.
    4. Расширение окна:  Iterate through the array using right pointer.
    5.                   Add the current element to sum.
    6.Сужение невалидного окна: while (sum > k)
    7.Вычисление длины 	right - left + 1
    8. maxLength = Math.max(maxLength, currentLength)

    \Pseudocode:

    for(int right = 0; right < arr.length; right++){
        sum += arr[right];
        while(sum > k){
            sum -= arr[left];
            left++;
            }
         int currentLength = right - left + 1;
         maxLength = Math.max(maxLength, currentLength);
        }

    */


    public static int longestSubarray(int[] nums, int k){

        int left = 0;
        int sum = 0;
        int maxLength = 0;

        for(int right = 0; right < nums.length; right++){
            sum += nums[right];
            while(sum > k){
                sum -= nums[left];
                left++;
            }
            int currentLength = right - left + 1;
            maxLength = Math.max(maxLength, currentLength);
        }

        return  maxLength;
    }

    public static void main(String[] args) {
        System.out.println(longestSubarray(new int[]{2, 1, 3, 2, 1, 1, 4}, 6));
        System.out.println(longestSubarray(new int[]{1, 2, 1, 1, 5}, 5));
        System.out.println(longestSubarray(new int[]{1, 1, 1, 1}, 3));
        System.out.println(longestSubarray(new int[]{5, 6, 7}, 3));
        System.out.println(longestSubarray(new int[]{1, 2, 3}, 10));
        System.out.println(longestSubarray(new int[]{}, 5));
        System.out.println(longestSubarray(new int[]{3}, 3));
    }
}
