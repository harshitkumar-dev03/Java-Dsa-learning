package Array_Arraylist;

public class nofixedcol {
    static void main(String[] args) {
        int [][] arr = {
                {1,2,3}, // first index
                {2,3}, // second index  arr2d[1][0] -->{2}
                {4,5,6,7} // third index  arr2d[2] --> {4,5,6,7}
        };
        for(int row = 0; row < arr.length; row++){
            for(int col = 0; col < arr[row].length; col++ ){
                System.out.print(arr[row][col]);
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
