import java.util.*;
public class calculator {
    public static void main(String[] args){
        Scanner num = new Scanner(System.in);
        char op = num.nextLine().charAt(0);
        var a = num.nextInt();
        var b = num.nextInt();

        switch(op){
            case '+':
              System.out.println("Addition : " + a + b);
              break;
            case '-':
                System.out.println("Subtraction : " + (a - b));
                break;
            case '*':
                System.out.println("Multiplication : " + a * b);
                break;
            case '/':
                if (b == 0){
                    System.out.println("It was Divisible");
                }
                else{
                    System.out.println("Division : " + a/b);
                }
                break;
            default:
                System.out.println("Invalid Operator");  
        }

    }
}
