class calc
{
    public int add(int a , int b)
    {
        int result = a+b;
        return result ;
    }
    //method overloading 
    public int add(int d , int e , int f)
    {
        int result = d+e+f;
        return result ;
    }
     //method overloading 
 //methods ke names same he but , parameter alag alag he 
     public double add(double a , double b )
     {
         double result = a+b;
         return result ;
    }
}
public class method_overloading {
    public static void main(String[] args) {
        calc obj = new calc();
        int result = obj.add(4,3);
        int res=obj.add(1,2,3);
         double res1=obj.add(4.4 , 5.6);
        System.out.println(result);
        System.out.println(res);
   System.out.println(res1);
     }
}





