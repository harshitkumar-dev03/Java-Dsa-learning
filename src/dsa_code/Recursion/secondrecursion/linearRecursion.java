package Recursion.secondrecursion;

import java.util.ArrayList;
import java.util.Arrays;

public class linearRecursion {
    public static void main(String[] args) {
        int [] arr= {2,3,4,5,4,6,8,9};
        int [] ans = new int[9];
        System.out.println(Arrays.toString(linearSearchReturnArray(arr,4,0,ans)));
    }
    static boolean linearSearch(int[] arr,int target,int i){
        if(i == arr.length){
            return false;
        }
        return arr[i]== target || linearSearch(arr,target,i+1);
    }
    static int linearSearchIndex(int[] arr,int target,int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == target){
            return i;
        }
        return linearSearchIndex(arr,target,i+1);
    }
    static int linearSearchIndexByLast(int[] arr,int target,int i){
        if(i == -1){
            return -1;
        }
        if(arr[i] == target){
            return i;
        }
        return linearSearchIndexByLast(arr,target,i-1);
    }
    static ArrayList<Integer> linearSearch(int[] arr,int target, int i, ArrayList<Integer> list){
        if(i == arr.length){
            return list;
        }
        if(arr[i] == target){
            list.add(i);
        }
        return linearSearch(arr,target,i+1,list);
    }

    static int[] linearSearchReturnArray(int[] arr,int target,int index, int [] ans){
        if(index == arr.length){
            return ans;
        }
        if(arr[index] == target){
            ans[index] = index;
        }
        return linearSearchReturnArray(arr,target,index+1,ans);
    }



}
