import java.util.Scanner;
public class Operators {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of A :");
        int A = sc.nextInt();
        System.out.println("Enter value of B :");
        int B = sc.nextInt();
        System.out.println("A : "+A);
        System.out.println("B : "+B);
        //check if number is positive
        if(A>0) {
            System.out.println("A is Positive.");
        }
        else{
            System.out.println("A is negative");
        }

        //check if number is positive and Even

        if((A > 0) && (A % 2 == 0)) {
            System.out.println("A is Positive and Even");
        }
        else{
            System.out.println("A is not Positive and Even");

        }
        //Arithmetic

        System.out.println(A+B);
        System.out.println(A-B);
        System.out.println(A*B);
        System.out.println(A/B);
        System.out.println(A%B);

        //Relational

        System.out.println(A<B);
        System.out.println(A>B);
        System.out.println(A>=B);
        System.out.println(A<=B);
        System.out.println(A==B);
        System.out.println(A!=B);

        //Ternary

        int smaller = (A < B) ? A : B;
        System.out.println(smaller);

        //Assignmet

        System.out.println(A+=2);
        System.out.println(A-=2);
        System.out.println(A*=2);
        System.out.println(A/=2);
        System.out.println(A%=2);
        System.out.println(A==2);

        //Unary

        System.out.println(A++);
        System.out.println(++B);
        System.out.println(A--);
        System.out.println(--B);
        System.out.println(A+B);

        //Bit-wise

        System.out.println(A&B);
        System.out.println(A|B);
        System.out.println(~B);
        System.out.println(B>>1);
        System.out.println(A<<1);
        System.out.println(A^B);

        //Logical

        System.out.println((A<B)&&(A==B));
        System.out.println((A>B)||(A<B));
        System.out.println(!(A==B));
    }
}