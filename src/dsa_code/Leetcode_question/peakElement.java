package Leetcode_question;

public class peakElement {
    static void main(String[] args) {
        int[] arr= {0,10,5,2};
        System.out.println(peakIndex(arr));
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
}
