package Bitwiseoperator;

import java.util.ArrayList;

public class factorOfNumber {
    static void main(String[] args) {
        int num = 40;
        factor(40);

    }
    static void factor(int num){
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 1; i <= Math.sqrt(num); i++){
            if(num % i == 0){
                System.out.println(i + "");
                list.add(num/i);
            }
        }
        for(int i = list.size(); i > 0; i--){
            System.out.println(list.get(i-1));
        }
    }



}
