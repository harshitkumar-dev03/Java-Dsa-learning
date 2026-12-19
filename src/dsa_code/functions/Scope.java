package functions;

public class Scope {
    static void main(String[] args) {
        String naam = "kartik"; // this also available in this scope
        int a = 20;
        int b= 30;
        String rahul = "rahul";
        {
            a = 30;  // outer variable can accessible
            int c  = 20;
            System.out.println(rahul); //can access
        }
      //  System.out.println(c); // giving error cant not access out side of the scoop

        // for loop has its own scope
       for(int i = 0; i < 20; i++){
           // int a = 20; // cant reinitialized inside
           int d = 90;   // cant use outside the loop scope
       }

    }

    static void scope(int value){    // this initialization is only accessible in this scope
        int num;
        String name; // this also accessible in this scope cant use outside the scope

    }

    static void swap(int num1 , int num2){
        int temp = num1;
        num1 = num2;    // it doest change or swap the  value because in java there is no concept of
        num2 = temp;    // pass by reference only pass the copy of reference
          // in scoping concept this change is available only in this scope of the swap function
    }
}
