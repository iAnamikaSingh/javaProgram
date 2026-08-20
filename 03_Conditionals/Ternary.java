import java.util.Scanner;
public class Ternary {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your age : ");
        int age = in.nextInt();
        in.close();

        // Ternary Syntax
        // Condition ? Statement1 : Statement2
        // Statement1 runs when Condition is true
        
        // Statement2 runs when Condition is false
        String res = age >= 18 ? "You are eligible to vote" : "You cannot vote";

        System.out.println(res);
    }
}
