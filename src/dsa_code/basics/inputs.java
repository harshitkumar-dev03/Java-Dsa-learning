package basics;

import java.util.Scanner;

public class inputs {
    static void main(String[] args) {
        // introducing scanner class in java
        //print an integer
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number which you want to print");
        int num = sc.nextInt();
        float flo = sc.nextFloat();
        System.out.println(num);

        //print an string
        System.out.println("Enter a string :");
        String name = sc.nextLine();
        String nam = sc.next();        // print only first word of the string
        System.out.println(name);
        System.out.println(nam);
    }
}
