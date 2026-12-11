import java.util.*;
public class decisionmaking2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char letter = sc.nextLine().charAt(0);
        char lower = Character.toLowerCase(letter);
        if(!Character.isLetter(lower) || letter>= 127){
            System.out.println("Enter a Alphabet");
        }
        else if(lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u'){
            System.out.println("Vowel");
        }
        else{
            System.out.println("Consonant");
        }
    }
}