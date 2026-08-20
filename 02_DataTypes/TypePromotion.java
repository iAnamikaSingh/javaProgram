public class TypePromotion {
    public static void main(String[] args) {
        byte num = 20;
        System.out.println("original numVal = " + num);

        num = (byte)(num + 40); //typecasting 
        //we need to typecast into byte to store in byte  as it has become int

        System.out.println("numVal after adding 40 = " + num);

        // performig num + 40 will promote num from byte into int look at the following rule;

        /*
            Rules for type promotion

            byte -> short -> char -> int -> long -> float -> double

            if(one operand is double){
                the whole expression is promoted to double 
            }else if(one operand is float){
                the whole expression is promoted to float
            }else if(one operand is long){
                the whole expression is promoted to long
            }else{
                the whole expression is promoted to int 
            }
        */
       

        char ch = 'A'; // A has a Unicode value of 65
        int n = ch + 4; // 65 + 4 = 69, before calculation char(A) is promoted to int(65)   
        System.out.println("ch + 4 = " + n );

        
    }
}
