import java.util.Scanner;
import java.util.Arrays;
public class InputArray {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your marks of previous exam: ");
        int marks[]= new int[5];

        //Taking marks as input and storing in array
        for(int i=0; i<marks.length; i++){
            marks[i] = in.nextInt();
        }
        
        //Printing the marks array
        System.out.println(Arrays.toString(marks));  

        //Another example
        System.out.print("What's your name? ");
        String fullName = in.nextLine();

        System.out.print("Who are your friends (Enter 5 friends name)? ");
        String[] friends = new String[5];
        
        for(int i=0; i<friends.length; i++){
            friends[i] = in.next();
        }

        System.out.println("Hi, " + fullName);
        System.out.print("Good to know you have ");
        for(String each: friends){
            System.out.print(each + ", ");
        }
        System.out.print("as friends.");

        in.close();

    }
}
