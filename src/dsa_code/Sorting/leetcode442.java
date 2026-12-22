package Sorting;

import java.util.ArrayList;

public class leetcode442 {
    static void main(String[] args) {
       int[] nums = {4,3,2,7,8,2,3,1};
       //int[] nums = {1};
        System.out.println(duplicate(nums));
    }
    static ArrayList<Integer> duplicate(int[] arr){
        int i = 0;
        while(i < arr.length){
            int correctIndex  = arr[i] -1;
            if(arr[i] != arr[correctIndex]){
                int temp = arr[i];
                arr[i] = arr[correctIndex];
                arr[correctIndex] = temp;
            }else{
                i++;
            }
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int j = 0 ; j < arr.length; j++){
            if(j+1 != arr[j]){
               list.add(arr[j]);
            }
        }
        return list;
    }
}
