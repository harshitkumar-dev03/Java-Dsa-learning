package Recursion.third;

public class patternQuestion {
    static void main(String[] args) {
        recPattern(4,0);
    }
    static void recPattern(int row,int col){
        if(row == 0){
            return;
        }
        if(row > col){
            recPattern(row,col+1);
            System.out.print("*");
        }else{

            recPattern(row-1,0);
            System.out.println();
        }
    }
    static void recPattern2(int row,int col){
        if(row == 0){
            return;
        }
        if(row > col){
            System.out.print("*");
            recPattern2(row,col+1);
        }else{
            System.out.println();
            recPattern2(row-1,0);
        }
    }

}
