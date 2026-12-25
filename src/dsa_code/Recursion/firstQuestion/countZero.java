package Recursion.firstQuestion;

public class countZero {
    static void main(String[] args) {
        countZeros(203040000,0);
    }
    static void countZeros(int num , int count){
        if(num <=0){
            System.out.println(count);
            return;
        }
        if(num %10 == 0){
            countZeros(num/10,count+=1);
        }else{
            countZeros(num/10,count);
        }
    }
}
