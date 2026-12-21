package Leetcode_question;

public class leetCode1095 {
    static void main(String[] args) {

    }
    static int peakIndex(int[] num) {
        int start = 0;
        int end = num.length - 1;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (num[mid] > num[mid+1]) {
                end = mid;
            } else{
                start = mid+1;
            }
        }
        return start;
    }
    static int leetCode1095(int[] num, int target) {
        int left = Check(num,target,false);
        int right = Check(num,target,true);
        if(left != -1){
            return left;
        }
        return right;
    }


    static int Check(int[] num, int target, boolean flag){
        int peak = peakIndex(num);
        if(flag){
            int start = peak;
            int end = num.length-1;
            while(start <= end){
                int mid = start+ (end -start)/2;

                if(target > num[mid]){
                    end = mid - 1;
                } else if (target < num[mid]) {
                    start = mid + 1;
                }else{
                    return mid;
                }
            }
            return -1;
        }
        else{
            int start = 0;
            int end = peak;

            while (start <= end) {
                int mid = start + (end - start) / 2;

                if (target > num[mid]) {
                    start = mid + 1;
                } else if (target < num[mid]) {
                    end = mid - 1;
                } else {
                    return mid;
                }
            }
            return -1;
        }
    }
}
