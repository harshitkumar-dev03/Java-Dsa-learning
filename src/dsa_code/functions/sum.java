package functions;

import java.util.Scanner;

public class sum {
    static void main(String[] args) {
       // sum();
       //int ans = sum1();
       // System.out.println(ans);
        System.out.println(sum3(20,20));
    }


    static int sum3(int num1 , int num2){
        return num1 + num2;
    }

    static void sum(){
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("the sum of num1 and num2 is :" + (num1+num2));
    }

    static int sum1(){
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        return num1 + num2;
       // System.out.println("this will never execute");
    }


}
