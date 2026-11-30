package mock_live_coding_practice.bro_code_data_structures_and_algorithms;

public class BinarySearch {

    public static void main(String[] args) {
        int[] arr = new int[100];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
        int index = binarySearch(arr, 8);
        System.out.println(index);
    }
    public static int binarySearch(int[] a, int key){
        //low index
        int low = 0;
        //high index
        int high = a.length - 1;

        while (low <=high){
            //formula how to find middle index
            int middle = low + (high - low) / 2;
            //get the value of middle index
            int value = a[middle];
            //print for tracking
            System.out.println("Middle value is: " + value);

            //compare middle "value" with "key/target" 49 ? 8
            if (value < key) low = middle + 1; //false
            else if (value > key) high = middle - 1; // true -> high = middle - 1  : 99 -> 48
            else return middle;
            //after first iteration low = 0 , high = 48
            //same cycle:
            // 1.find middle index between 0 and 48
            //2.get middle value (24)
            //3. compare middle value with key/target value ||  mv < key/target -> low = middle value + 1   || mv > key -> high = middle - 1;
        }
        return -1;
    }
}
