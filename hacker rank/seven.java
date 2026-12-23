import java.util.*;
public class seven{
    public static void main(String[] args){

        System.out.println("Enter thr total members and how many groups ???????? ----");
        Scanner sc = new Scanner(System.in);
        int totalplayers = sc.nextInt();
        int eachmem = sc.nextInt();

        int divideplayers = totalplayers / eachmem;
        int leftplayers = totalplayers % eachmem;

        System.out.println("The number players in each team is "+divideplayers+" and left over is "+ leftplayers);
    }
}