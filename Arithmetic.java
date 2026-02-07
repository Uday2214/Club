import java.util.Scanner;
public class Arithmetic {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of A :");
        int A = sc.nextInt();
        System.out.println("Enter value of B :");
        int B = sc.nextInt();
        System.out.println("A : "+A);
        System.out.println("B : "+B);
        System.out.println(A+B);
        System.out.println(A-B);
        System.out.println(A*B);
        System.out.println(A/B);
        System.out.println(A%B);
    }
}