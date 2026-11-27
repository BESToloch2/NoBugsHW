package mock_live_coding_practice.nobugs;

import java.util.*;
import java.util.stream.IntStream;

public class OperationsWithArray {

    /*Find max and min*/
    public static int max(int[] arr){
        if (arr.length == 0) throw new IllegalArgumentException("Array can`t be empty");
        int max = arr[0];
        for(int number : arr){
            if (number > max) max = number;
        }
        return max;
    }

    /*Find second largest num*/
    public static int secondMax(int[] arr){
        int max = arr[0], second = arr[0];
        for(int number : arr){
           if (number > max){
               second = max;
               max = number;
           } else if (number > second && number < max) {
               second = number;
           }
        }
        return second;
    }

    public static OptionalInt secondMaxAdvanced(int[] arr){
        return Arrays.stream(arr).distinct().boxed().sorted(Comparator.reverseOrder()).skip(1).mapToInt(Integer::intValue).findFirst();
    }


    /*Remove all duplicates [1,2,3,1,4,2,2,5] -> [1,2,3,4,5]

    Algorithm:
    1) add all values into LinkedHashSet
    2) Iterate through array and create a new array
    * */

    public static int[] removeDuplicates(int[] arr){
        Set<Integer> seen = new LinkedHashSet<>();
        for (int number : arr)seen.add(number);

        int[] newArr = new int[seen.size()];

        int i = 0;
        for(int n : seen) newArr[i++] = n;

        return newArr;
    }

    public static void printArray(int[] arr){
        for (int n : arr){
            System.out.print(n + " ");
        }
        System.out.println();
    }

    public static int[] removeDuplicatesAdvanced(int[] arr){
        return Arrays.stream(arr).distinct().toArray();
    }

    /*Reverse array [1,4,3,2] -> [2,3,4,1]
    * Algos:
    * 1) iterate through arr and put into new arr Disadvantages: need to use more memory
    * 2) iterate from beginning until middle of arr and use mirror swap  */
    public static void reverse(int[] arr){
        for (int i = 0; i < arr.length/2; i++) {
            int temp = arr[i];
            arr[i] =  arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }
    }

    public static int[] reverseAdvanced(int[] arr){
        return IntStream.range(0, arr.length).map(i -> arr[arr.length - i - 1]).toArray();
        }

        /*Remove all target nums*/

    public static int[] removeAll(int[] arr, int target){
        List<Integer> list = new ArrayList<>();
        for (int n : arr){
            if (n != target) list.add(n);
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    public static int[] removeAllAdvanced(int[] arr, int target){
        return Arrays.stream(arr).filter(n -> n != target).toArray();
    }


    public static void main(String[] args) {
        int[] arr = {1,4,3,2};
        int[] arr1 = {1,2,4,0};
        int[] arr2 = {1,2,3,1,4,2,2,5};
        int[] arr3 = null;
        int[] arr4 = {};


        reverse(arr);
        printArray(arr);
        printArray(reverseAdvanced(arr1));

        printArray(removeAll(new int[]{1,3,4,5}, 3));



    }
}
