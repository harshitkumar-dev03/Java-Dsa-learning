package binarySearchIn2d;

import java.util.Arrays;

public class stricSort {
    static void main(String[] args) {
        int[][] arr = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };
        System.out.println(Arrays.toString(search(arr,10)));
    }
    static int[] binarySearch(int[][] matrix , int row , int cStart, int cEnd, int target){
        while(cStart <= cEnd){
            int bMid = cStart + (cEnd - cStart)/2;
            if(matrix[row][bMid] == target){
                return new int[]{row ,bMid};
            } else if (matrix[row][bMid] < target) {
                cStart = bMid + 1;
            }else{
                cEnd = bMid - 1;
            }
        }
        return new int[] {-1,-1};
    }


    static int[] search(int[][] matrix , int target){
        int row = matrix.length;
        int col = matrix[0].length;

        if(row == 1){
            return binarySearch(matrix,0,0,col-1,target);
        }
        int rStart = 0;
        int rEnd = row -1;
        int mCol = col/2;
        while(rStart < (rEnd-1)){
             int mid = rStart + (rEnd-rStart)/2;
             if(matrix[mid][mCol] == target){
                 return new int[] {mid , mCol};
             } else if (matrix[mid][mCol] < target) {
                rStart =mid;
             }else{
                rEnd = mid;
             }
        }
        if(matrix[rStart][mCol] == target){
            return new int[] {rStart,mCol};
        }
        if(matrix[rEnd][mCol] == target){
            return new int[] {rEnd,mCol};
        }
        if(matrix[rStart][mCol-1] >= target){
            return binarySearch(matrix,rStart,0,mCol-1,target);
        }
        if(matrix[rStart][mCol+1] <= target && target <= matrix[rStart][col-1]){
            return binarySearch(matrix,rStart,mCol+1,col-1,target);
        }
        if(matrix[rEnd][mCol-1] >= target){
            return binarySearch(matrix,rEnd,0,mCol-1,target);
        }else{
            return binarySearch(matrix,rEnd,mCol+1,col-1,target);
        }
    }
}
