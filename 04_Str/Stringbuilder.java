public class Stringbuilder {
    public static void main(String[] args){

        //StringBuilder a mutable class 
        //Mutable means an object can modified without making a new object which is not possible in String
        //So if we want some modification, so choosing StringBuilder over String can be better from memory perspective
        
        //Problem in string
        String favColor = "white";
        // favColor is a reference variable in stack memory
        // pointing to white stored in string pool JVM(managed memory)

        favColor = "black";
        System.out.println(favColor);
        //now same reference variable favColor is pointing to black but white still remains in heap
        //white pointed by no reference variable, so eventually during garbage collection white is removed.
        //so a lot of modification in a string eventually leads to lots  objects pointed by no refernce variable 
        //and the program becomes memory inefficient

        //Appending 
        StringBuilder sb1 = new StringBuilder("Hello");
        sb1.append(" World!");
        System.out.println(sb1); //Hello World!

        //Insertion
        StringBuilder sb2 = new StringBuilder("Mhan");
        sb2.insert(1, 'o');
        System.out.println(sb2); //Mohan

        //Replacement
        sb2.replace(0,3, "Am"); //Moh is repalced and end index 3 is explicit so it is not repalced
        System.out.println(sb2); //Aman

        //Reversing
        sb2.reverse();
        System.out.println(sb2); //namA

        //Deletion
        StringBuilder sb3 = new StringBuilder("Anamika Singh");
        sb3.delete(4,7);
        System.out.println(sb3); //Anam Singh
        sb3.deleteCharAt(8); // Anam Sinh
        sb3.append('a'); //Anam Sinha
        System.out.println(sb3);

        //Length
        System.out.println(sb3.length()); //10

        //Finding Character at a particular index
        System.out.println(sb3.charAt(3)); //m

        //Setting character at some index
        sb3.setCharAt(3, 'j'); //Anaj Sinha and it returns void so don't put inside sysout
        System.out.println(sb3);  

        //Converting to String
        System.out.println(sb3.toString());

        System.out.println("----------------------------------------------------------");
        //Capacity
        StringBuilder actoress = new StringBuilder("");
        System.out.println(actoress);  
        System.out.println(actoress.capacity()); //By default Stringbuilder starts with a capacity of 16. 
        actoress.append("Emma Watson is a Hollywood actoress"); 
        System.out.println(actoress);
        System.out.println(actoress.capacity()); //as number of characters increases capacity increases too
        System.out.println(actoress.length());
    }
}
