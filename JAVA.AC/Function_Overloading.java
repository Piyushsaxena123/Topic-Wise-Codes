public class Function_Overloading {
    // // Function_Overloading by using Parameters ==>>
    
    // public static int sum(int a, int b){
    //     return a + b ;
    // }
    
    // public static int sum(int a, int b, int c){
    //     return a + b + c ;
    // }

    // // public static float sum(int a, int b){// // The error comes of data or return type because in function overloading 
    // //     return a + b; // in parameters change you can done only in parameters not in data type (and only using same function name).
    // // }
    
    // public static void main(String[] args) {
    //     System.out.println("sum of two integer number = " + sum(5,5));
    //     System.out.println("sum of three integer number = " + sum(5,2,3));
    // }




    // Function_Overloading by using Data Types ==>>
    public static int sum(int a, int b){
        return a+b;
    }
    public static float sum(float a, float b){
        return a+b;
    }

    public static void main(String[] args) {
        System.out.println("sum of integer number = " + sum(5,9));
        System.out.println("sum of float number = " + sum(5.5f,5.9f));
    }
}
