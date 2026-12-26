package Recursion.third;

import java.util.Arrays;

public class selection {
    static void main(String[] args) {
        int [] arr= {5,4,3,6,7,8};
        selection2(arr,0,arr.length-1,0);
        System.out.println(Arrays.toString(arr));
    }

    static void selectionSort(int[] arr, int start,int end){
        if(end == 0){
            return;
        }
        int max = maxValue(arr,start,end);
        swap(arr,max,end);
        selectionSort(arr,start,end-1);
    }

    static void swap(int[] arr, int first,int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
    static int maxValue(int[] arr,int s, int e){
        int max = s;
        for(int i = s; i <= e; i++){
            if(arr[i] > arr[max]){
                max = i;
            }
        }
        return max;
    }
    static void selection2(int[] arr, int start, int end, int max){
        if(end == 0){
            return;
        }
        if(start < end) {
            if (arr[start] > arr[max]) {
                selection2(arr, start + 1, end, start);
            } else {
                selection2(arr, start + 1, end, max);
            }
        }else{
            swap(arr,max,end-1);
            selection2(arr,0,end-1,0);
        }
    }

















}
