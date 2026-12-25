package Bitwiseoperator;

public class sieveOfEratosthenes {
    static void main(String[] args) {
        int num = 20;

        boolean[] arr = new boolean[num+1];
         sieve(num,arr);
    }

    static void sieve(int num , boolean[] arr){
        for(int i = 2; i *i <= num; i++){
            if(!arr[i]){
                for(int j = i *2; j <= num; j+=i ){
                    arr[j] = true;
                }
            }
        }
        for(int i = 2; i <= num; i++){
            if(!arr[i]){
                System.out.println(i);
            }
        }
    }


}
