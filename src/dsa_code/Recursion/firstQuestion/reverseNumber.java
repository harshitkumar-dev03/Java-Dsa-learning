package Recursion.firstQuestion;

public class reverseNumber{
    static void main(String[] args) {
        System.out.println(rev(12345,0));
    }

    static int rev(int num,int sum){
        if(num <=0 ){
            return sum;
        }
        sum = sum * 10 + num%10;
        return rev(num/10,sum);
    }




}
