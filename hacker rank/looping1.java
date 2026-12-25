import java.util.*;
public class looping1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Year : ");
        int i = sc.nextInt();
        while(!(i % 4 == 0 && i % 100 != 0 || i % 400 == 0)){
            i++;
        }
        System.out.println("Nearest Leap year is : " + i);
    }
    
}
