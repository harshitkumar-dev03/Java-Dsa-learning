package Array_Arraylist;

import java.util.Arrays;

public class Swap {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        swap(arr,2,3);
        System.out.println(Arrays.toString(arr));
     }


     static void swap (int[] num , int index1, int index2){
        int temp  = num[index1];
        num[index1] = num[index2];
        num[index2] = temp;
     }
}
