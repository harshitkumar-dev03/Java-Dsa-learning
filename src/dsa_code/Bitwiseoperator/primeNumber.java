package Bitwiseoperator;

public class primeNumber{
    static void main(String[] args) {
        int num = 20;
        for (int i = 1; i< num; i++){
            System.out.println(i + "" + checkPrime(i));
        }

    }

    static boolean checkPrime(int num) {
        if(num <= 1){
            return false;
        }
        int i = 2;
        while (i * i <= num) {
            if ((num % i) == 0) {
                return false;
            }
                i++;
        }
        return true;
    }
}
