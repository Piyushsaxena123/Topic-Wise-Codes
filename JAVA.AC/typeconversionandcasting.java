public class typeconversionandcasting {
public static void main(String[] args) {
    // int a = 25;
    // long b = a;
    // System.err.println(b); // This is done by using implicit or widening or Type conversion.

    // BUT ==>>
    // long a = 25;
    // int b = a; //  possible lossy conversion from long to int
    // System.out.println(b);

    // THIS IS DONE BY USING TYPE CASTING OR NARROWING OR EXPLICIT CONVERSION ==>>

    //    long c = 25;
    //    int d = (int)c; // This is done by using type casting.
    //    System.out.println(d);


    // IN JAVA THEIR IS  = TYPE PROMOTION IN EXPRESSION.

    /*1. JAVA AUTOMATICALLY PROMOTES EACH BYTES,SHORT,OR CHAR OPERAND TO
    INT WHEN EVALUATING AN EXPRESSION.
     */
    // char a = 'a';
    // short b = 50;
    // byte c = 25;
    // int bt = (a + b + c);
    // System.out.println(bt);

    // TYPE CONVERSION IS ALSO POSSIBLE IN IT ==>>

    // char f = 'a';
    // short g = 50;
    // byte h = 25;
    // byte bt = (byte)(f + g + h);
    // System.out.println(bt);

    /*
     * 2. IF ONE OPERAND IS LONG , FLOAT, OR DOUBLE THE WHOLE EXPRESSION IS PROMOTED TO LONG,FLOAT,DOUBLE RESPECTIVELY ==>>
     */
    int a = 10;
    float b = 20.25f;
    long c = 25;
    double d = 30;
    double ans = (a+b+c+d);
    System.out.println(ans);

}    
}
