package Recursion.secondrecursion;

public class rotatedBinarySearch {
    static void main(String[] args) {
         int[] arr = {4,5,6,7,8,1,2,3};
        System.out.println(rotatedBinary(arr,7,0,arr.length));
    }
    static int rotatedBinary(int[] arr, int target, int start, int end){
        if(start > end){
            return -1;
        }
        int mid = start + (end -start)/2;
        if(arr[mid] == target){
            return mid;
        }
        if(arr[start] <= arr[mid]){
            if(arr[start] <= target && target < arr[mid]) {
                return rotatedBinary(arr, target, start, mid - 1);
            }else {
                return rotatedBinary(arr,target,mid+1,end);
            }
        }
        if(target <= arr[end] && target > arr[mid]){
            return rotatedBinary(arr,target,mid+1,end);
        }else{
            return rotatedBinary(arr,target,start,mid-1);
        }
    }
}
