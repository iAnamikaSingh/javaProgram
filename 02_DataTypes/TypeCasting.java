public class TypeCasting {
    public static void main(String[] args) { 
        byte b = 123;
        int c = b ; //smaller data type can be converted into bigger ones
        System.out.println(c);

        int marks = 98;

        /*
        byte mathScore = marks; //not possible

        larger data type int cannot be converted into smaller one byte 
        therfore typecasting from int to byte is required before storing into byte

        */
       byte mathScore = (byte)(marks); //typecasting 
       System.out.println(mathScore);
       
    }
}
