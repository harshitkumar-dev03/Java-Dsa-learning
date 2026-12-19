package conditions;

import java.util.Scanner;

public class loop {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Syntax of loop
        /*
          1. for loop
          for(initialization ; condition ; increment/decrement){
          // code
          }
         */
        int num1 = input.nextInt();
        for(int num = num1 ; num1 < 20; num1++){
            System.out.println(num1);
        }
        /*
          2. while loop

          while(condition){
              //code
                           }
         */

        int num2 = input.nextInt();
        while(num2 < 20){
            System.out.println(num2);
            num2++;
        }

        /*
        3. do - while loop
        do{
        code block
        }while(condition)
         */
        do{
            System.out.println(num2);
            num2++;
        }while(num2 < 30);
    }
}
