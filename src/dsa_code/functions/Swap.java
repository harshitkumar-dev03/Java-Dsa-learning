package functions;

import java.util.Arrays;

public class Swap {
    static void main(String[] args) {
        int a = 10;
        int b = 20;
        swap(a,b);
        System.out.println(a + " " + b);
        String naam  = "kartik";
        change(naam);
        System.out.println(naam);
        int[] arr = {1,23,3,45,6,6765,556};
        changearr(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void swap(int num1 , int num2){
        int temp = num1;
        num1 = num2;    // it doest change or swap the  value because in java there is no concept of
        num2 = temp;    // pass by reference only pass the copy of reference
    }

    // another example
    static void change(String name){
        name = "Harshit kumar";
    }


    // the example where real change is reflect
   static void changearr(int[] nums){
        nums[1] =4324;
   }

   // this is the best example of pass by copy of reference

}
