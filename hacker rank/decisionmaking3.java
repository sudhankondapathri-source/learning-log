import java.util.*;
public class decisionmaking3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String game = sc.nextLine();
        String lower = game.toLowerCase();
        String playerB = " ";

        if (lower.equals("scissors")){
            playerB = "Rock";
        }
        else if(lower.equals("rock")){
            playerB = "Paper";
        }
        else if(lower.equals("paper")){
            playerB = "Scissors";
        }
        System.out.println(playerB);
    }
}