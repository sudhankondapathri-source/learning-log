import java.util.*;
public class six{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        float first = sc.nextFloat();
        float second = sc.nextFloat();

        double squareRoot = Math.sqrt(first);
        double power = Math.pow(first,second);
        double absolute = Math.abs(first);
        double Abssecond = Math.abs(second);

        System.out.println("Square root of first number : "+ squareRoot);
        System.out.println("Power of first number to second number : "+ power);
        System.out.println("Absolute value of first number : "+ absolute);
        System.out.println("Absolute value of second number : "+ Abssecond);
    }
}