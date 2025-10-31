import java.util.Scanner;
public class prime {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n;
        System.out.print("Enter the number: ");
        n=sc.nextInt();
        int flag=0;
        if(n==1 || n==0){
            System.out.println(n+ " is not a prime number ");
        }
        else{
            for(int i=2;i<n;i++){
                System.out.println(i);
                if(n%i==0){
                    System.out.println(n+ " is not a prime number");
                    flag=flag+1;
                    break;
                }
            }
                if(flag==0){
                    System.out.println(n+" is a prime number");
                }
            }
            sc.close();
        }
    }
