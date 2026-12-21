package Leetcode_question;

public class findPivot {
    static void main(String[] args) {

    }
    static int pivot(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            int mid = start + (end -start)/2;
            if(mid < end && arr[mid] > arr[mid+1]){
                return mid;
            }
            if(mid > start && arr[mid] < arr[mid-1]){
                return mid-1;
            }
            if(arr[start] <= arr[mid]){
                start = mid +1;
            } else {
                end = mid -1;
            }


        }
        return -1;
    }
}
