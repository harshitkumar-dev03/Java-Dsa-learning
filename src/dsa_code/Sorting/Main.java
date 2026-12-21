package Sorting;

import java.util.Arrays;

public class Main {
    public static void main(String[] args){
        int[] arr = {2,3,5,4,1};
       // bubbleSort(arr);
       // selectionSort(arr);
        //insertionSort(arr);
        cycleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void cycleSort(int[] arr){
        int i =0;
        while(i< arr.length){
            int correctIndex = arr[i] -1;
            if(arr[i] != arr[correctIndex]){
                swap(arr,i,correctIndex);
            }else{
                i++;
            }
        }
    }
    static void insertionSort(int[] arr){
        for(int i = 0; i< arr.length-1; i++){
            for(int j = i + 1; j > 0; j--){
                if(arr[j-1] > arr [j]){
                    swap(arr,j-1,j);
                }
                else{
                    break;
                }
            }
        }
    }
    static void selectionSort(int[] arr){
        for(int i = 0; i < arr.length; i++){
            int last = arr.length-i-1;
            int max = maxValue(arr,0,last);
            swap(arr,max,last);
        }
    }


    static int maxValue(int[]arr,int start, int end){
        int max = start;
        for(int i = start+1; i <= end ; i++){
            if(arr[i] > arr[max]){
                max= i;
            }
        }
        return max;
    }
    static void bubbleSort(int[] arr){
        boolean noSwap = true;
        for(int i =0; i < arr.length; i++){
            for(int j = 1 ; j < arr.length-i; j++){
                if(arr[j-1] > arr[j]){
                    swap(arr,j-1,j);
                    noSwap = false;
                }
            }
            if(noSwap){
                break;
            }
        }
    }
    static void swap(int[] arr,int first,int second){
       int temp = arr[first];
       arr[first] = arr[second];
       arr[second] = temp;
    }
}
