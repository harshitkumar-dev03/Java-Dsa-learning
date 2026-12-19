package Array_Arraylist;

import java.util.Scanner;

public class Inputs {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
//        arr[0] = 1;
//        arr[1] = 2;
//        arr[2] = 3;
//        System.out.println(arr[2]);

        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        for (int num : arr) {
            System.out.println(num);
        }
    }
}
