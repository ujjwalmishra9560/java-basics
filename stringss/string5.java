public class string5 {
    public static void main(String[] args) {
        // string concatenation
        // technique of connecting two or more string together to create a new string is known as string concatenation .
        // + operator 
        // string.concat() method 
        String s1 = new String("ujjwal");
        s1 = s1.concat("Mishra");
        //yha pe heap ke andar ek naya string ban rha he (change nai ho rha he )
        //  bas reference change ho rha he 
        System.out.println(s1);



        String a="PWjava";
        String b=a.concat("skill");
        // string b heap area me ayega jab bhi ham koi inbuild method ko use krre to tab 
        String c=new String ("PWjava");
        c=c.concat("skill");
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);



        String x="Ujjwal"; //Scp me jeaga 
        String y="Ujjwal" + "MIshra";  //Scp
        String z= "Ujjwal" + "Mishra" + "ghaziabad"; //scp
        String xy = x + y ; //ye heap area me rhega as concate 
        //krne ke liye refrence variale ka use kr liya he 
        System.out.println(y);
        System.out.println(z);
        System.out.println(xy);
        a="ujjwal"+100+90;
        b=100+90+"ujjwal";
        System.out.println(a);
        System.out.println(b);








    }
}
