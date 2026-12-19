package Linearsearch;

public class leetcodeeasy {
    static void main(String[] args) {
    int [] num = {12,345,2,6,7896};
        System.out.println(evenDigit(num));
    }

    static int evenDigit(int[] num){
        int count = 0;
        for(int item : num){
            int flag = 0;
            while(item > 0){
                item = item/10;
                flag ++;
            }
            if(flag % 2 == 0){
                count++;
            }
        }
        return count;
    }
}
