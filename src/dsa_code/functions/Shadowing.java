package functions;

public class Shadowing {
    static int x = 30;
    static void main(String[] args) {
       int x = 90; // this is known as shadowing
        System.out.println(x);
        sum();
    }

    static void sum(){
        System.out.println(x);
    }
}
