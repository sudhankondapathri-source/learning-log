import java.util.*;
public class decionmaking1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if ((num % 400 == 0) || num % 4 == 0 && num % 100 !=0){
            System.out.println("Event is Scheduled");
        }
        else{
            System.out.println("No event is Scheduled");
        }
    }
}