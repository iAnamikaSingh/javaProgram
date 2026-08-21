import java.util.ArrayList;
public class Arraylist {
    public static void main(String[] args){
        
        // An ArrayList is a mutable class,
        // an ArrayList object can be modified without creating a new ArrayList object

        ArrayList<String> languages = new ArrayList<>();
        languages.add("Python");
        languages.add("JavaScript");
        languages.add("C");
        languages.add("Java");

        languages.add(2, "Go");     // Add at index
        System.out.println(languages);

        System.out.println(languages.get(3));  // Get element

        languages.set(3, "C++");    // Update element

        languages.remove(3);        // Remove by index
        languages.remove("Go");    // Remove by object

        System.out.println(languages);
        System.out.println(languages.size());

    }
}
