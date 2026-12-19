package functions;

public class Funcoverloading {
    static void main(String[] args) {

    }
    static int sum(int a, int b){
        return a;
    }                                 // function name are same but there parameters are diff
                                      // this is method overloading
    static int sum(int a, int b, int c){
        return c;
    }
}
