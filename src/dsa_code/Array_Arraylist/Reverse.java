package Array_Arraylist;

import java.util.Arrays;

public class Reverse {
    static void main(String[] args) {
        int [] arr = {23,45,56,67,78,89,12};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void reverse(int[] num){
        int start = 0;
        int end = num.length-1;
        for(int i = 0; i < num.length/2; i++){
            swap(num,start,end);
            start ++;
            end --;
        }
    }
    static void swap (int[] num , int index1, int index2){
        int temp  = num[index1];
        num[index1] = num[index2];
        num[index2] = temp;
    }
}
