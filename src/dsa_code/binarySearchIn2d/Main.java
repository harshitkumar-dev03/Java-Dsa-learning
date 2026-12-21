package binarySearchIn2d;

import java.util.Arrays;

public class Main {
    public static void main(String[] args){
        int[][] arr = {{1,2,3},
                {4,5,6},
                {7,8,9},
                {10,11,12}
        };
        System.out.println(Arrays.toString(searchIn2d(arr,12)));
    }


    static int[] searchIn2d(int[][] arr , int target){
        int row = 0;
        int col = arr[0].length -1;

        while(row < arr.length && col >= 0){
        if(arr[row][col] == target){
            return new int[]{row,col};
        }
        if(arr[row][col] < target){
            row++;
        }else{
            col--;
        }}
        return new int[] {-1,-1};
    }
}
