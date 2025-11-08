import java.util.Scanner;
public class areaofcircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float pi = 3.14f;
        int r = sc.nextInt();
        float area = pi*r*2;
        System.out.println(area);
        sc.close();

    }
}
