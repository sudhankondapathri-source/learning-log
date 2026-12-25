import java.util.*;
public class looping2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        if (!(sc.hasNextInt())){
            return ;
        }
        int coins = sc.nextInt();
        int totalcoins = 0;
        for(int i = 1; i <= coins; i++){
            totalcoins += (int) i*i;
        }
        System.out.println("Total coins : "+ totalcoins);
    }
}