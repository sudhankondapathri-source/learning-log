import java.util.*;
public class one{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int age = sc.nextInt();
        float CGPA = sc.nextFloat();
        sc.nextLine();
        char grade = sc.nextLine().charAt(0);

        System.out.println("Name: "+ name);
        System.out.println("Age: "+ age);
        System.out.printf("CGPA: %.2f%n", Math.floor(CGPA * 100)/100);
        System.out.println("Grade: "+ grade);
    }
}