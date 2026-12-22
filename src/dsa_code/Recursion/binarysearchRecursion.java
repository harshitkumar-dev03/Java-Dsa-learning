package Recursion;

public class binarysearchRecursion {
    static void main(String[] args) {
        int[] arr= {1,2,3,4,5,6,7,8,9};
        System.out.println(binaryRecursion(arr,8,0,arr.length-1));
    }
    static int binaryRecursion(int[] arr, int target,int start,int end){
        if(start > end){
            return -1;
        }
        int mid = start + (end -start)/2;
        if(target == arr[mid]){
            return mid;
        }
        if(target > arr[mid]){
            return binaryRecursion(arr,target,mid+1,end);
        }else {
            return binaryRecursion(arr,target , start, mid -1);
        }
    }
}
