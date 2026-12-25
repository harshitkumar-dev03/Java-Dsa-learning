package Recursion.firstQuestion;

public class leetcode1342 {
    static void main(String[] args) {
        int count = 0;
        System.out.println(countOperations(2,3));
        //System.out.println(numberOfStep(14,count));
    }

    // first we solve it by bit manupulation
    static int numberOfSteps(int num) {
        int count = 0;
         while(num > 0){
             if((num & 1) == 0){
                 num = num / 2;
                 count ++;
             }else{
                 num = num -1;
                 count ++;
             }
         }
         return count;
    }

    static int numberOfStep(int num,int count){
        if(num == 0){
            return count;
        }
        if(num%2 == 0){
            return numberOfStep(num/2,count+=1);
        }else{
            return numberOfStep(num -1,count+=1);
        }
    }
    static int countOperations(int num1, int num2) {
        int count =0;
        return count(num1,num2,count);
    }
    static int count(int num1, int num2,int count){
        if(num1 == 0 || num2  ==0){
            return count;
        }
        if(num1 >= num2){
            return count(num1 -2 , num2,count+1);
        }else{
            return count(num1,num2-2,count+1);
        }
    }


}
