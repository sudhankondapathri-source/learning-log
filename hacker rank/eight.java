import java.util.*;
public class eight {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first Dollar details : ");
        int dollar1 = sc.nextInt();
        int cents1 = sc.nextInt();
        System.out.println("Enter Second Dollar details : ");
        int dollar2 = sc.nextInt();
        int cents2 = sc.nextInt();

        int totaldollar = dollar1 + dollar2;
        int totalcents = cents1 + cents2;
        int firstnum = totalcents / 100;
        int lasttwo = totalcents % 100;
        int totaldollars = totaldollar + firstnum;
        System.out.println("Total Dollars $$ : " + totaldollars);
        System.out.println("Total Cents " + lasttwo);
    }
    
}
