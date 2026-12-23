import java.util.*;
public class decisionmaking5{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        double time = sc.nextDouble();
        double price ;

        if (time == 13.30){
            price = 2;
            System.out.printf("$%.2f%n", price);
        }
        else if(age < 13 ){
            price = 2;
            System.out.printf("$%.2f%n", price);
        }
        else {
            price = 5;
            System.out.printf("$%.2f%n", price);
        }
    }
}