import java.util.Scanner;
public class Conditionals {
    public static void main (String[] args){
        // If- else
        Scanner in  = new Scanner(System.in);

        System.out.println("Is it raining? (Yes/No)");
        String res = in.next();

        in.close();

        if(res.equals("Yes")  || res.equals("yes")){ 
            
            // using res == "Yes" will compare whether both res and "yes" 
            // contains the same address pointing to the same object

            System.out.println("Take umbrella outside!");
            
        }else if(res.equals("No")  || res.equals("no")){
            System.out.println("Enjoy your day without umbrella!");
        }else{
            System.out.println("Invalid Response!");
            return;
        }
        
        
    }
}
