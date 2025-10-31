public class post_pre {
    public static void main(String[] args) {
        //post increment 
        int a=5;
        int b=a++;
        //a ki value turant change ho jaegii lekin b me purani save kr lega 
        System.out.println(a);
        System.out.println(b);
        //pre increment
        int c=5;
        int d=++c;
        System.out.println(c);
        //yha pr ++c me dono jaga c ki value change ho jaegi 
        System.out.println(d);
    }
}
