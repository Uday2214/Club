import java.util.Scanner;
public class Average{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter sub1 marks :");
        int sub1 = sc.nextInt();
        System.out.println("Enter sub2 marks :");
        int sub2 = sc.nextInt();
        System.out.println("Enter sub3 marks :");
        int sub3 = sc.nextInt();
        float average = (sub1+sub2+sub3)/3;
        System.out.println("Average = "+average);
    }
}