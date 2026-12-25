import java.util.*;
public class looping3 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean isprime = true;
        if(n <= 1){
            isprime = false;
        }
        else{
            for(int i = 2; (long) i*i <= n; i++){
                if(n % i == 0){
                    isprime = false;
                }
            }
        }
        if (isprime == true){
            System.out.println(n+" is prime Number ");
        }
        else{
            System.out.println("Not a prime Number");
        }

    }
}
