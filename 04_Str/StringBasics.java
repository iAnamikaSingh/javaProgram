
public class StringBasics {
    public static void main(String[] args){

        String name = new String("Anamika");

        String fullName = new String("Anamika"); 
        // An another object Anamika having a reference variable fullName is created because of new keyword
         
        boolean res = name == fullName; 

        // here it is checked whether both reference variable name and fullName
        // point to the same object or not but the value is not compared

        System.out.println(res);  //false
        // prints false as both reference variables point to different objects stored in different locations in heap

        String n = "Anam";
        String fn = "Anam"; // The same object Anam is now pointed by two reference variables- n and fn
        boolean response = n == fn; 
        System.out.println(response);  //true
        // prints true as both reference variables point to the same object
        // as fn is not created by new keyword

        //concatenation 
        String str = "riana";
        String num = "467";
        String pass = str.concat(num); //riana467
        System.out.println(pass);

        int num1 = 89; // 89 is stored in num1 and there is no reference variable at all
        int num2 = 89;
        boolean result = num1 == num2; // Here the comparison of actual values take place
        System.out.println(result); //true
    }
}
