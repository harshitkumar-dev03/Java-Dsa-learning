package Leetcode_question;

public class Main {
    static void main(String[] args) {

    }

    static int binarySearch(int[] num , int target) {
        int start = 0;
        int end = num.length - 1;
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
}