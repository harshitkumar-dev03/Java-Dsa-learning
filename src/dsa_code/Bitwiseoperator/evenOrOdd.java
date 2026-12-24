package Bitwiseoperator;

public class evenOrOdd {
    static void main(String[] args) {
        System.out.println(isEvenOrOdd(14));
    }
    static String isEvenOrOdd(int num){
        if((num & 1) == 0){
              return "Number is even";
        }else{
            return "number is odd";
        }
    }
}
