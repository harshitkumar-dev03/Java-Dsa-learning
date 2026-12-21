package Leetcode_question;

import java.util.Arrays;

public class leetCode34 {
    static void main(String[] args) {
        int[] arr= {5,7,7,8,8,10};
        System.out.println(Arrays.toString(similar(arr,8)));
    }
    static int[] similar(int[] num, int target){
        int start = 0;
        int end = num.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (num[mid] > target) {
                end = mid - 1;
            } else if (num[mid] < target) {
                start = mid + 1;
            } else {
                    if(num[mid] == num[mid + 1]){
                        return new int[] {mid, mid+1};
                    }
                    else{
                        return new int[]{mid-1 , mid};
                    }
            }
        }
        return new int[] {-1,-1};
    }
}
