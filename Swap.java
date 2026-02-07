import java.util.Scanner;
public class Swap{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value of a:");
        int a = sc.nextInt();
        System.out.println("enter value of b:");
        int b= sc.nextInt();
        a=a-b;
        b=a+b;
        a=b-a;
        System.out.println(a);
        System.out.println(b);
        a=a*b;
        b=a/b;
        a=a/b;
        System.out.println(a);
        System.out.println(b);
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println(a);
        System.out.println(b);
    }
}