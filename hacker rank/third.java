import java.util.*;
public class third{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        if(N % 2 != 0){
            System.out.println("Weird");
                }
        else if(N >= 2 && N <= 6){
            System.out.println("Not weird");
        }
        else if(N >= 6 && N <= 20){
            System.out.println("Weird");
        }
        else{
            System.out.println("Not Weird");
        }
    }
}