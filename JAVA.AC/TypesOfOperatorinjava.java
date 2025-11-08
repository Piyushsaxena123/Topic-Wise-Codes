import java.util.Scanner;;
public class TypesOfOperatorinjava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 1. ARITHMETIC OPERATOR ==>
        // 2. RELATIONAL OPERATOR ==>
        // 3. LOGICAL OPERATOR ==>
        // 4. BITWISE OPERATORS(BIT MANIPULATION) ==>
        // 5. ASSIGNMENT OPERATORS ==>

// 1. ARITHMETIC OPERATOR ==>
        //  \\
       //    \\
      //      \\
/*    a).      b).
    Binary     Unaray
 * 
 */
// a) Binary operators ==>>
// int a = 10;
// int b = 5;

// System.out.println("add = " + (a+b));
// System.out.println("sub = " + (a-b));
// System.out.println("mul = " + (a*b));
// System.out.println("div = " + (a/b));
// System.out.println("mod = " + (a%b));

// b). Unaray operator ==>>

// int c = 10;
// int d = 5;

// System.out.println(c);
// System.out.println("post increment = " + (c++)); // 10
// // System.out.println("pre increment = " + (++c)); // 11


// System.out.println("pre decrement = " + (--d)); // 4
// // System.out.println("post decrement = " + (d--)); // 5

// 2. RELATIONAL OPERATOR ==>

// int s = 10;
// int f = 5;

// System.out.println(s==f); // flase
// System.out.println(s!=f); // true
// System.out.println(s>f);  // true
// System.out.println(s<f);  // flase
// System.out.println(s>=f); // true
// System.out.println(s<=f); // flase


// 3. LOGICAL OPERATOR ==>

// int q = 5;
// int w = 0;
// int e = 7;
// int r = 1;

// System.out.println("Logical AND = " + ((q>w)&&(e>r))); // true (T T = T otherwise F)
// System.out.println("Logical OR = " + ((q<w)&&(e<r))); // flase (F F = F otherwise T)
// System.out.println("Logical NOT = " + !(q>w)); // false (T => F and F => T)


// 4. BITWISE OPERATORS(BIT MANIPULATION) ==>



 // 5. ASSIGNMENT OPERATORS ==>

//  int x = 10;
//  int v = 5;

//  System.out.println(x = v); // 5
//  System.out.println(x += v); // x = x + v , 10 + 5 = 10
//  System.out.println(x -= v); // x = x - v , 10 - 5 = 5
//  System.out.println(x *= v); // x = x * v , 10 * 5 = 50
//  System.out.println(x /= v); // x = x / v , 10 / 5 = 2
//  System.out.println(x %= v); // x = x % v , 10 % 5 = 0


// 6. Ternary operators ==>>
int number = 4;
String type = ((number % 2) == 0)? "EVEN" : "ODD";
System.out.println(type);


        sc.close();
    }
}
