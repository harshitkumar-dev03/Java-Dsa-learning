package Sorting;

public class leetcode287 {
    static void main(String[] args) {
      int[] arr= {3,1,3,4,2};
        System.out.println(findDuplicate(arr));
    }
    static int findDuplicate(int[] arr) {
        int i = 0;
        while(i < arr.length){
            int correctIndex  = arr[i] -1 ;
            if(arr[i] != arr[correctIndex]){
                int temp = arr[i];
                arr[i] = arr[correctIndex];
                arr[correctIndex] = temp;
            }else{
                i++;
            }
        }
        for(int j = 0 ; j < arr.length; j++){
            if(j+1 != arr[j]){
                return arr[j];
            }
        }
        return -1;
    }
}
