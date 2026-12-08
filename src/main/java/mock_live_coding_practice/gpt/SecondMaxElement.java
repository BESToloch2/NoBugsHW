package mock_live_coding_practice.gpt;

public class SecondMaxElement {
    /*
    Requirements: int arr[] -> int second max element

    Constraints:
    arr can not be null -> IllegalArgumentException
    array can not be empty or -> IllegalArgumentExceptio
    Один элемент	IllegalArgumentException
    Все элементы одинаковые	IllegalArgumentException
    Time Complexity	O(n)
    Auxiliary Space Complexity	O(1)
    Negative numbers	Allowed
    Duplicate elements	Allowed
    Input array modification	Not allowed

    DryRun:
    [10, 10, 5, 8]	-> secondMax = 8
    max = arr[0];  10
    secondMax = null;

    //Trace Table.
    index   arr[i]  max     secondMax
    1       10      10      10                 10 ? 10    10 >? 10  and 10 < max
    2       5       10      5
    3       8       10      8

    Algorithm:
    int max = arr[0];
    Integer secondMax = null;  //Nullable Wrapper (Integer = null).

    for(int i = 1; i < arr.length; i++){

        if(arr[i] > max) {
            secondMax = max;
            max = arr[i];
            } else if {
            (arr[i] < max && (secondMax == null || arr[i] > secondMax)){   //Distributive Law.
            secondMax = arr[i];
        }
     }
    return if(secondMax == null) return throw new IllegalArgumentException("All elements are same");

    [10, 5, 8, 20, 3]	10
[4, 9, 2, 9, 7]	7
[-10, -3, -7, -1]	-3
   */

    public static int findSecondMax(int[] arr) {
        if (arr == null || arr.length < 2)
            throw new IllegalArgumentException("Array can not be null or have size less then 2");

        int max = arr[0];
        Integer secondMax = null;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if (arr[i] < max && (secondMax == null || arr[i] > secondMax)) {          //Distributive Law.
                secondMax = arr[i];
            }
        }
        if (secondMax == null)
            throw new IllegalArgumentException("Array must contain at least two distinct elements");
        return secondMax;
    }
    //Time Complexity: O(n),  Auxiliary Space Complexity: O(1)

    public static void main(String[] args) {
        try {
            System.out.println(findSecondMax(null));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(findSecondMax(new int[]{}));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(findSecondMax(new int[]{1}));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            System.out.print(findSecondMax(new int[] {5,5,5,5,5}));
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(findSecondMax(new int[] {10, 5, 8, 20, 3}));
        System.out.println(findSecondMax(new int[] {4, 9, 2, 9, 7}));
        System.out.println(findSecondMax(new int[] {-10, -3, -7, -1}));
        System.out.println(findSecondMax(new int[] {10, 10, 5, 8}));
        System.out.println(findSecondMax(new int[] {10, 5}));
        System.out.println(findSecondMax(new int[] {0, Integer.MIN_VALUE}));
    }
}
