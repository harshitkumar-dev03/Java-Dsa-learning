package functions;

public class Questions {
    static void main(String[] args) {
        isPrime(17);
    }
    static void isPrime(int num){
        int i = 2;
        while(Math.sqrt(num) > i){
            int rem = num % i;
            if(rem == 0){
                System.out.println("this is not a prime number");
                return;
            }
            i++;
        }
        System.out.println("this is a prime number");
    }
}
