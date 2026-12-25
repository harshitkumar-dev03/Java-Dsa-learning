package Recursion.firstQuestion;

public class number {
    static void main(String[] args) {
      //  revPrint(10);
        System.out.println(factorial(5));
    }


    static void printNum(int num){
        if(num == 0){
            return;
        }
        System.out.println(num);
        printNum(num-1);
    }


    static void revPrint(int num){
        if(num == 0){
            return;
        }
        revPrint(num-1);
        System.out.println(num);
    }
    static int factorial(int num){
        if(num == 1){
            return 1;
        }
        return num * factorial(num-1);
    }

}
