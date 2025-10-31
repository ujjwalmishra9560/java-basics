import java.util.Scanner;
public class demo1 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the Age");
        int age=sc.nextInt();
        System.out.println("Age is "+age);
        double a;
        System.out.println("enter the average: ");
        a=sc.nextDouble();
        System.out.println("avg is "+a);
        String name;
        System.out.println("enter the name");
        name=sc.next();
        System.out.println("entered name :"+name);
        sc.close();

    }
}
