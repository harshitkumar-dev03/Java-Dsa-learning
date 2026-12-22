package Sorting;

import java.util.Arrays;

public class leetcode645 {
    static void main(String[] args) {
       int[] nums = {1,2,2,4};
        System.out.println(Arrays.toString(findErrorNums(nums)));
    }
    static int[] findErrorNums(int[] arr) {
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
        int[] ans = new int[2];
        for(int j = 0 ; j < arr.length; j++){
            if(j+1 != arr[j]){
                ans[0] = arr[j];
                ans[1] = j+1;

            }
        }
        return ans;
    }
}
