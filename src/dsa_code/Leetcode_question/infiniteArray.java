package Leetcode_question;

public class infiniteArray {
    static void main(String[] args) {

    }
    static int binarySearch(int[] num , int target) {
        if(num.length == 0){
            return -1;
        }
        int start = 0;
        int end = findIndexLast(num,target);
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (num[mid] > target) {
                end = mid - 1;
            } else if (num[mid] < target) {
                start = mid + 1;
            } else {
                return mid;
            }

        }
        return -1;
    }
    static int findIndexLast(int[] arr ,int target){
        int end = 1;
        while(target > arr[end]){
            end = end *2;
        }
        return end;
    }
}
