import java.util.*;
public class five {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        float money = sc.nextFloat();
        int convert = (int) money;
        int roundup = (int) Math.ceil(money);
        int rounddown = (int) Math.floor(money);

        System.out.println("Money :" + money );
        System.out.println("Conerted to Int : "+ convert);
        System.out.println("round up : "+ roundup);
        System.out.println("Round down : "+ rounddown);

    }
}