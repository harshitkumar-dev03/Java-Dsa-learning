package Leetcode_question;

public class rotatedArray {
    static void main(String[] args) {

    }
    static int searchIndexInRotated(int[] arr, int target){
        if(arr.length == 0){
            return -1;
        }
        int mount = searchPeak(arr);
        int left = orderAgnostic(arr,target,0,mount);
        int right = orderAgnostic(arr,target,mount+1,arr.length-1);
        if(left != -1){
            return left;
        }
        return right;
    }

    static int searchPeak(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            int mid = start + (end -start)/2;
            if(arr[mid] < arr[mid+1]){
                start= mid + 1;
            }else{
                end  = mid;
            }
        }
        return start;
    }

    static int orderAgnostic(int[] arr , int target, int start, int end){
        if(arr[start] < arr[end]){
            while(start <= end){
                int mid = start + (end - start)/2;
                if(arr[mid] > target){
                    end = mid -1;
                } else if (arr[mid] < target) {
                    start = mid + 1;
                }else {
                    return mid;
                }
            }

        }
        else{
            while(start <= end){
                int mid = start + (end - start)/2;
                if(arr[mid] > target){
                    start = mid+1;
                } else if (arr[mid] < target) {
                    end = mid -1;
                }else {
                    return mid;
                }
            }
        }
        return -1;
    }
}
