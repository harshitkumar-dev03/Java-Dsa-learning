package Array_Arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Arraylist {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       ArrayList<Integer> list = new ArrayList<>(10);
       list.add(5);
       list.add(10);
        list.add(1);
        list.add(9);
        list.add(8);
        list.add(7);
        System.out.println(list.get(2));

        ArrayList<ArrayList<Integer>> list1 = new ArrayList<>();

        for (int i = 0; i < 3; i++){
            list1.add(new ArrayList<Integer>());
        }
        for (int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
            list1.get(i).add(sc.nextInt());}
        }
        System.out.println(list1);
    }
}
