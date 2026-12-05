package mock_live_coding_practice.nobugs;

import java.util.Arrays;

public class TwoPointersPractice {

    /*find sum of two nums
     * [0,1,2,3,4,5]   target:7 (2 + 5)
     * */
    public static int[] findSumOfTwoNums(int[] arr, int target) {
        int head = 0;
        int tail = arr.length - 1;
        int[] result = new int[2];

        for (int i = 0; i < arr.length; i++) {
            if (arr[tail] >= target) tail = arr.length - i - 1;
            if (arr[tail] < target) {
                if (arr[head] + arr[tail] == target) {
                    break;
                }else {
                    head = i;
                }
            }
        }
        result[0] = arr[head];
        result[1] = arr[tail];
        if (arr[head] + arr[tail] != target) throw new ArithmeticException("No such sum");
        return result;
    }

        public static void main (String[]args){

            System.out.println(Arrays.toString(findSumOfTwoNums(new int[]{0, 1, 2, 3, 4, 5}, 7)));
            System.out.println(Arrays.toString(findSumOfTwoNums(new int[]{0, 1, 2, 3, 4, 7, 8}, 7)));
            System.out.println(Arrays.toString(findSumOfTwoNums(new int[]{0, 1, 3, 4, 5}, 7)));
            System.out.println(Arrays.toString(findSumOfTwoNums(new int[]{0, 1, 3, 5}, 7)));
        }
    }
