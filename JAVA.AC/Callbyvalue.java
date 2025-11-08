public class Callbyvalue {
//     public static void main(String[] args) {
//     // Without Using Function ==>>
//     int a = 3;
//     int b = 5;
//     // Swap - Value Exchangr ==>>

// int temp = a;
// a = b;
// b = temp;
// System.out.println("a = " + a);
// System.out.println("b = " + b);
//     }

// BY USING CALL BY VALUE(IN JAVA ALWAYS USE CALL BY VALUE HERE IS NOT EXIST CALL BY REFERENCE DUE SENDING ONLY COPY NOT ORIGINAL VALUE OF MAIN)
// IN CALL BY REFERENCE SEND THE ORIGINAL FILE TO CHANGE IN IT BUT IN JAVA WE HAVE ONLY COPY NOT GETTING ORIGINAL FUNCTION TO CHANGE .
// public static void swap(int a, int b){ // Here ew get copy of main function .
//     int temp = a;
//     a = b;
//     b = temp;
// System.out.println("a = " + a); // If we print the value from here on that case we get a = 7 , b = 6.
// System.out.println("b = " + b); // The correct swap result becasue in this function change the copy ogf original function.

// }
// public static void main(String[] args) {
//     int a = 6;
//     int b = 7;
//     swap(a, b);
//     // System.out.println("a = " + a); // If we print the value from here on that case we get a = 6 , b = 7.
//     // System.out.println("b = " + b); // not get swap because in function we send copy of original main function.
// }





// ANOTHER EXAMPLE OF CALL BY VALUE ==>>

public static void changea(int a) {
    a = 10;
}
public static void main(String[] args) {
    int a = 5;
    changea(a);
    System.out.print("We get the value of a = " + a); 
    // we get the answer a = 5 because of call by value 
    // because it gives the original value which was writtne in main.
    
}



}
