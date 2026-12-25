package Recursion.secondrecursion;

public class sortedArray {
    public static void main(String[] args){
        int [] arr = {1,2,3,4,5,6,7};
        System.out.println(sortedArrays(arr,0));

    }

    static boolean sortedArrays(int[] arr,int i){
         if(i == arr.length-1){
             return true;
         }
         return arr[i] < arr[i+1] && sortedArrays(arr,i+1);
    }
}
