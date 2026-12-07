package mock_live_coding_practice.gpt;

public class SecondMaxElement {
    /*
    Requirements: int arr[] -> int second max element

    Constraints:
    secondMaxElement can not be equal max element -> IllegalArgumentException
    arr can not be null -> IllegalArgumentException
    array can not be empty or -> IllegalArgumentException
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
    secondMax = arr[0]; 10

    index   arr[i]  max     secondMax
    1       10      10      10                 10 ? 10    10 >? 10  and 10 < max
    2       5       10      5
    3       8       10      8

    Algorithm:
    int max = arr[0];
    Integer secondMax = null;
    for(int i = 1; i < arr.length; i++){

        if(arr[i] > max) {
            secondMax = max;
            max = arr[i];
            } else if {
            (arr[i] < max && (secondMax == null || arr[i] > secondMax)){
            secondMax = arr[i];
        }
     }
    return if(secondMax == null) return throw new IllegalArgumentException("All elements are same");

    [10, 5, 8, 20, 3]	10
[4, 9, 2, 9, 7]	7
[-10, -3, -7, -1]	-3
   */

}
