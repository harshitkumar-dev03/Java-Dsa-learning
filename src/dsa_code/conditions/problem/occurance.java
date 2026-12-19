package conditions.problem;
import java.util.Scanner;
public class occurance {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long num  = sc.nextLong();
        int num1 = sc.nextInt();
        int count = 0;
        while(num > 0){
            if(num%10 == num1){
                count++;
            }
            num = num / 10;
        }
        System.out.println(count);
    }
}
