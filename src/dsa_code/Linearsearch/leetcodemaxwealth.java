package Linearsearch;

public class leetcodemaxwealth {
    static void main(String[] args) {
//     int[][] arr= {
//             {1,5},
//             {7,3},
//             {3,5}
//     };
        int[][] arr = {
                {1,2,3},
                {3,2,1}
        };
        System.out.println(max(arr));
    }
    static int max(int[][] num){
        int max = 0;
        for(int[] row : num){
            int sum = 0;
           for(int i = 0; i < row.length; i++){
                sum = sum + row[i];
                if(sum > max){
                    max = sum;
                }
           }
        }
        return max;
    }
}
