package functions;

import java.util.Arrays;

public class Varargs {
    static void main(String[] args) {
        varargs(2,3,434,3,23434,34,2,423,42);
    }



    static void varargs(int ...v){  // its makes an array of variable length internally
        System.out.println(Arrays.toString(v));
    }
//    it can be a string also
    static void varargs1(String ...v){  // its makes an array of variable length internally
        System.out.println(Arrays.toString(v));
    }

    static void varargs3(int a , int b, String c , String ...v){

    }
}


