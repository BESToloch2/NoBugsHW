package mock_live_coding_practice.gpt;

public class MaxNumberInArray {
    /*
    * Requirements: prinimaem int[] -> return max number in array  Restrictions: array can`t be empty and can`t be null , can`t use util method
    * Dry Run: [1,5,7,9,3,1,] -> 9
    * Brute Force: Linear Scan
    * Choose data structure and algorithm: int max; enhanced for loop();
    * */

    public static int findMax(int[] array){
        if (array == null || array.length == 0) throw new IllegalArgumentException("Array cannot be null or empty");
        int max = array[0];
        for (int n : array) if (n > max) max = n;
        return max;
    }

    public static void main(String[] args) {
        System.out.println(findMax(new int[]{3, 7, 2, 9,4}));
        System.out.println(findMax(new int[]{10, 5, 3,}));
        System.out.println(findMax(new int[]{1, 3, 5, 10}));
        System.out.println(findMax(new int[]{-8, -3, -12, -1}));
        System.out.println(findMax(new int[]{5, 5, 5, 5}));
        System.out.println(findMax(new int[]{42}));
        System.out.println(findMax(new int[]{-5, 0, -2}));
        try{
            System.out.println(findMax(new int[]{}));
        }catch (IllegalArgumentException e){
            System.out.println("Empty exception condition work");
        }
        try{
            System.out.println(findMax(null));
        }catch (IllegalArgumentException e){
            System.out.println("Null exception condition work");
        }
    }
}
