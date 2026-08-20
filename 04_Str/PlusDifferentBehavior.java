public class PlusDifferentBehavior {
    public static void main(String[] args) {
        
        // Plus shows two behaviors of addition and concatenation.

        // If there are only primitives except boolean in expression it adds them.
            byte b = 10;
            short s = 1000;
            char ch = 'D'; //Unicode value: 68
            int i = 5; 
            int res = b+s+ch+i;   //1083
            System.out.println(res);

        // If there is a String in the expression then concatenation (appending one after the other) happens.
            String firstName = "Abraham";
            String lastName = "Lincoln";
            String fullName = firstName +" "+ lastName; //Abraham Lincoln
            System.out.println(fullName); 
            
 
        // If there is a mixed expression of String and primitives excluding boolean
        //  start evaluating from left taking two values at a time. 
            System.out.println(5+7+"john"+4+8+6); 
            // 12john18  => wrong      
            // ans: 12john486

        /*
        Explanation: 
            5+7+"john"+4+8+6
            Step1: 12+"john"+4+8+6 //since, int+int = int (evaluation)
            Step2: "12john"+4+8+6 //as int + string = string (concatenation)
            Step3: "12john4"+8+6 //as string + int = string (concatenation)
            Step4: "12john48"+6 //again, string + int = string (concatenation)
            Step5: "12john486" //string + int = string (concatenation)

        */
    }
}
