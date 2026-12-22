package Sorting;
import java.util.ArrayList;
public class numbers {
    static void main(String[] args) {
        //int[] arr= {4,3,2,7,8,2,3,1};
        int[] arr ={1,1};
        System.out.println(sort(arr));
    }
  static ArrayList<Integer> sort(int[] arr){
      ArrayList<Integer> list = new ArrayList<>();
        int i = 0;
        while(i < arr.length){
            int correctIndex  = arr[i] -1;
            if(arr[i] != arr[correctIndex]){
               int temp = arr[i];
               arr[i] = arr[correctIndex];
               arr[correctIndex] = temp;
            }else{
                i++;
            }
        }
        for(int j = 0 ; j < arr.length; j++){
            if(j+1 != arr[j]){
                list.add(j+1);
            }
        }
        return list;
  }
}
