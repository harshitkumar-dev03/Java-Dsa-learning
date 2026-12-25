package Recursion.firstQuestion;

public class sumOfDigit {
    static void main(String[] args) {
        System.out.println(sumOfDigits(12340453));
    }


    static int sumOfDigits(int num){
        if(num <= 0){
            return 0;
        }
        int rem = num % 10;
        return rem + sumOfDigits(num/10);
    }
}
