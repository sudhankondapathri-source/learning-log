import java.util.*;
public class decisionmaking4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num < 100 || num > 999){
            System.out.println("Invalid number");
        }
        else{
            int middlenum = (num/ 10)% 10;
            if(middlenum % 3 == 0){
                System.out.println("Trendy Number");
            }
            else{
                System.out.println("Not a Trendy Number");
            }
        }
    }
}