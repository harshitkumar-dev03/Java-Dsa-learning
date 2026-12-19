package Array_Arraylist;

import java.util.Arrays;
import java.util.Scanner;

public class twodarray {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // does not nessesry to give the number of column because of
        //internal implementation of the array;
        int[][] arr = new int[3][3];


        int [][] arr2d = {
                {1,2,3}, // first index
                {2,3}, // second index  arr2d[1][0] -->{2}
                {4,5,6,7} // third index  arr2d[2] --> {4,5,6,7}
        };

        // input and output in 2d arrays
         for(int row = 0; row < arr.length; row++){
             for(int col = 0; col < arr[row].length; col++ ){
                   arr[row][col] = sc.nextInt();
             }

         // output
         }
        for(int row = 0; row < arr.length; row++){
            for(int col = 0; col < arr[row].length; col++ ){
                System.out.print(arr[row][col]);
            }
            System.out.println();
        }
        for(int row = 0; row < arr.length; row++){
            System.out.println(Arrays.toString(arr[row]));
        }

        for(int[] num : arr){
            System.out.println(Arrays.toString(num));
        }
    }
}
