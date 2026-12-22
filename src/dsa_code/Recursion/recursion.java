package Recursion;

public class recursion {
    static void main(String[] args) {
        recFibbo(8,0,1,0);
    }



    static void fibbonaci(int times){
        int i = 0;
        int a = 0;
        int b= 1;
        int sum = 0;
        while(i < times){
            System.out.println(a);
            sum = a + b;
            a = b;
            b  = sum;
            i++;
        }
    }
    static void recFibbo(int times,int a , int b,int sum){
        if(times < 2){
            System.out.println(a);
            return;
        }
        sum = a + b;
        a = b;
        b = sum;
        recFibbo(times -1,a, b ,sum);
    }
}
