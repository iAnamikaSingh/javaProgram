public class Primitives {
    public static void main(String[] args) {

        //Java has 8 primitive data types as follows:

        // syntax for a variable : datatype variable = value;

        byte b = 123; //Range: [-128,127], takes:1byte  in memory(1B)
        short s = 1223; //Range: [-32768, 32767], 2B
        char c = 'r'; // 2B
        int i = 34354654; //Range: [-2bi, 2bi], 4B
        long l = 33435943535l; //8B
        float f = 454.8906f; //f is written as all the decimal values are bydefault double, 4B
        double d = 35.443535; //8B
        boolean bool = true; //boolean data type has only two values: true and false

        //printing all the data types
        System.out.println(b);
        System.out.println(s);
        System.out.println(c);
        System.out.println(i);
        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
        System.out.println(bool);

    }
}
