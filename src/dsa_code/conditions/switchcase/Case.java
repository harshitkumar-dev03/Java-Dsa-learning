package conditions.switchcase;

import java.util.Scanner;

public class Case {
    public static void main(String[] args){
        System.out.println("hello world");
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the name of fruit :");
        String fruit = sc.nextLine();
        int day = sc.nextInt();
        /*
        Syntax for switch expression
        switch(expression){
        case 1:
        case 2:
        case 3:
        }
         */
        switch(fruit){
            case "mango":
                System.out.println("this is mango");
                break;
            case "orange":
                System.out.println("this is orange");
                break;
            case "guava":
                System.out.println("this is guava");
                break;
            default:
                System.out.println("this is default case in switch");
        }

        switch(fruit){
            case "mango" -> System.out.println("this is mango");
            case "orange" -> System.out.println("this is orange");
            case "guava" -> System.out.println("this is guava");
            default -> System.out.println("this is default case");
        }

        switch(day){
            case 1,2,3,4,5 -> System.out.println("this is weekday");
            case 6,7 -> System.out.println("this is weekend");
        }

        switch(day){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:  System.out.println("this is a weekday");
            case 6:
            case 7:
                System.out.println("these are weekend");
        }
    }
}
