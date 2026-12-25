package Recursion.secondrecursion;

import java.util.ArrayList;

public class returnArraylist {
    static void main(String[] args) {
        int[] arr = {2,3,4,1,4,5,6,7};
        System.out.println(returnArraylistCallInside(arr,4,0));
    }
    static ArrayList<Integer> returnArraylistCallInside(int[] arr, int target, int index){
     ArrayList<Integer> list = new ArrayList<>();
     if(index == arr.length){
         return list;
     }
     if(arr[index] == target){
         list.add(index);
     }
     ArrayList<Integer> ansFromBelowCall = returnArraylistCallInside(arr,target,index+1);
     list.addAll(ansFromBelowCall);
     return list;
    }
}
