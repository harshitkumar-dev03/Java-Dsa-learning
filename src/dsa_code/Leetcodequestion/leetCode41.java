package Leetcodequestion;

import java.util.Arrays;

public class leetCode41 {
    static void main(String[] args) {
       int [] arr= {7,8,9,11,12};
        System.out.println(cycleSort(arr));
    }

    static int cycleSort(int[] arr){
        int i = 0;
        while(i < arr.length){
            int correctIndex = arr[i]-1;
            if(arr[i] >0 && arr[i] <= arr.length && arr[i] != arr[correctIndex]) {
                int temp = arr[i];
                arr[i] = arr[correctIndex];
                arr[correctIndex] = temp;
            }else{
                i++;
            }
        }
        for(int j = 0; j < arr.length; j++){
            if(arr[j] != j + 1){
                return j+1;
            }
        }
        return arr.length-1;
    }
}
