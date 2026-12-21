package Leetcode_question;

public class leetCode {
    static void main(String[] args) {
        char[] arr= {'a','b'};
        System.out.println(linearSearch(arr,'z'));
    }
    static char binarySearch(char[] num , char target) {
        int start = 0;
        int end = num.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (num[mid] > target) {
                end = mid - 1;
            } else if (num[mid] < target) {
                start = mid + 1;
            } else {
                return num[mid];
            }
        }
        return num[start % num.length];
    }



    static char linearSearch(char[] num , char target){
        for(int i = 0; i < num.length; i++){
            if(target < num[i]){
                return num[i];
            }
        }
        return num[0];
    }
}
