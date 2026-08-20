import java.util.Scanner;
public class TakingInput{
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in); 
       //Scanner is a class whose object is created by calling constructor which is learnt in OOPS

       System.out.println("What's your name?");

       //Taking input
       String name = in.nextLine();
       in.close(); 

       //Printing the input after concatenation with "Welcome"
       System.out.println("Welcome " + name);

    }
}