package Bitwiseoperator;

public class cheakSetBit {
    static void main(String[] args) {
        System.out.println(setBit(64));
    }
    static int setBit(int num){
         int i = 1;
        while(num > 0){
            if((num & 1) == 1){
                return i;
            }else{
                num = num >> 1;
            }
            i++;
        }
        return -1;
    }
}
