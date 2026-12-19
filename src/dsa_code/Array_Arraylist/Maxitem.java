package Array_Arraylist;

public class Maxitem {
    static void main(String[] args) {
        int[] arr= {23,43,54,67,65,98,45,35};
        System.out.println(max(arr));
    }

    static int max(int[] arr){
        int max = arr[0];
        for(int i = 1; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
