class demo1
{
    static int a;
    static int b;

    int m;
    int n;

    static 
    {
        a=10;
        b=20;
        System.out.println("control in static block");
    }
    //java inizilization block     {     }
    // m and n instance variable he and object variable
    {
        m=100;
        n=200;
        System.out.println("control in non static block");
    }
    static void disp1()
    {
        System.out.println("value of static var a = " +a);
        System.out.println("value of static var a = " +b);
    }
    void disp2()
    {
        System.out.println("value of instance var m = " +m);
        System.out.println("value of instance var n =" +n);
    }
}

public class static1 {
    public static void main(String[]args)
    {
        System.out.println("hello");
        demo1 d = new demo1();
        demo1.disp1();
        d.disp1();
        d.disp2();
    }
}

