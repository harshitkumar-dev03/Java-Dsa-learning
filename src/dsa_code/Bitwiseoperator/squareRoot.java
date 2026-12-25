package Bitwiseoperator;

public class squareRoot {
    static void main(String[] args) {
        int a = 36;
        int position = 3;
        System.out.println(binaryRoot(36,3));
    }

    static double binaryRoot(int num,int position){
        double root = 0.0;
        int start = 0;
        int end = num;
        while(start <= end){
            int mid = start + (end -start)/2;
            if(mid * mid == num){
                return mid;
            } else if (mid * mid < num) {

                start = mid+ 1;
            }else{
                end = mid - 1;
                root = mid;

            }
        }
        double inc = 0.1;
        for(int i = 0 ;i < position; i++) {
            while (root * root < num) {
                root += inc;
            }
            root -= inc;

            inc = inc /10;
        }
       return root;
    }
}
