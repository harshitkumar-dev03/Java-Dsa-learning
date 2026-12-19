package Linearsearch;

import java.util.Arrays;

public class Searchtwodarray{
    static void main(String[] args) {
        int [][] arr = {
                {1,2,3,9},
                {4,108,6},
                {7,8,9,4,89}
        };
        int [] ans = linearSearch(arr,9);
        System.out.println(Arrays.toString(ans));
        System.out.println(searchMax(arr));
    }
    static int[] linearSearch(int[][] num, int target){
        if(num.length == 0){
            return new int[]{-1,-1};
        }
        for(int row = 0; row < num.length; row++){
            for(int col = 0; col < num[row].length; col++){
                if(target == num[row][col]){
                    return new int[]{row,col};
                }
            }
        }
        return new int[]{-1,-1};
    }


    static int searchMax(int[][] num){
        int max = num[0][0];
        for(int row = 0; row < num.length; row++){
            for(int col = 0; col < num[row].length; col++){
                if(max < num[row][col]){
                    max = num[row][col];
                }
            }
        }
        return max;
    }
}
