package conditions;

import java.util.Scanner;

public class conditionals {
    static void main(String[] args) {
       /*
      syntax of if-else
      if(expression true or false){
          if true than execute the code block
          }
        */
        Scanner sc = new Scanner(System.in);
        int salary = sc.nextInt();
        if(salary > 1000){
            System.out.println("you are at good paying job");
        } else if (salary == 1000) {
            System.out.println("your salary is equal 1000");
        } else{
        System.out.println("less paying job");}
    }
}
