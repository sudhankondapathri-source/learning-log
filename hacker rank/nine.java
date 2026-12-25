import java.util.*;
public class nine {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the details : ");
        double amount = sc.nextDouble();
        double interest = sc.nextDouble();
        double timeperiod = sc.nextDouble();

        double totalinterest = (amount * interest * timeperiod) / 100;
        double totalamount = amount + totalinterest;
        double totaldiscount = 0.02 * totalinterest;
        double finalamount = totalamount - totaldiscount ;

        System.out.printf("Interest : %.2f%n",totalinterest);
        System.out.printf("Total amount : %.2f%n",totalamount);
        System.out.printf("Total discount : %.2f%n", totaldiscount);
        System.out.printf("Final amount : %.2f%n",finalamount);
    }
}
