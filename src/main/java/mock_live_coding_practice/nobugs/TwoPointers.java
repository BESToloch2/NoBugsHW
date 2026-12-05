package mock_live_coding_practice.nobugs;

import java.util.Arrays;

public class TwoPointers {

    /*find sum of two nums
     * [0,1,2,3,4,5]   target:7 (2 + 5) return indexes 2, 5
     * */
    public static int[] findSumOfTwoNums(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while(left < right){
            int sum = arr[left] + arr[right];
            if (sum == target) return new int[]{left, right};

            if (sum < target) {
                left ++;
            } else {
                right --;
            }
        }
        throw new RuntimeException("No such elements");
    }

        public static void main (String[]args){

            System.out.println("Indexes of elements is: " + Arrays.toString(findSumOfTwoNums(new int[]{0, 1, 2, 3, 4, 5}, 7)));
            System.out.println("Indexes of elements is: " + Arrays.toString(findSumOfTwoNums(new int[]{0, 1, 2, 3, 4, 7, 8}, 7)));
            System.out.println("Indexes of elements is: " + Arrays.toString(findSumOfTwoNums(new int[]{0, 1, 3, 4, 5}, 7)));
            System.out.println("Indexes of elements is: " + Arrays.toString(findSumOfTwoNums(new int[]{0, 1, 3, 5}, 7)));
        }
    }
