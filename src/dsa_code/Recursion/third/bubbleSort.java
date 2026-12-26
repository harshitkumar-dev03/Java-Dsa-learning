package Recursion.third;

import java.util.ArrayList;
import java.util.Arrays;

public class bubbleSort {
    static void main(String[] args) {
        int [] arr= {5,4,3,6,7,8};
        recBubble(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static void recBubble(int[] arr,int start,int end){
        if(end == 0){
            return;
        }
        if(start < end){
          if(arr[start] > arr[start+1]){
            swap(arr,start,start+1);
          }
          recBubble(arr,start+1,end);
       }else{
            recBubble(arr,0,end-1);
        }
    }

    static void swap(int[] arr, int first,int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
