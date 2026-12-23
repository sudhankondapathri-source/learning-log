import java.util.*;
public class decisionmaking6{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Score : ");
        int score1 = sc.nextInt();
        int score2 = sc.nextInt();
        int score3 = sc.nextInt();

        int medium = 0;
        if(score1 >= score2 && score1 <= score3 || score1 <= score2 && score1 >= score3){
            medium = score1;
        }
        else if(score2 >= score1 && score2 <= score3 || score2 <= score1 && score2 >= score3){
            medium = score2;
        }
        else{
            medium = score3;
        }
        System.out.println("Medium number :: ");
        System.out.println(medium);
    }
}