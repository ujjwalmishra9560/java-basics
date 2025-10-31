public class Stringbuffer2 {
    public static void main(String[] args) {
        // final vs immutability
        String s=new String("Virat");
        System.out.println(s);
        s=s.concat(" kholi");
        System.out.println(s);
        s="ujjwal";
        System.out.println(s);

        final StringBuffer sb=new StringBuffer ("virat");
        sb.append("kholi");
        System.out.println(sb);
        //sb=new StringBuffer("sachin"); 
        //yha pe error dega agar final keyword likha he 
        // agar koi naya object banaya to error ayega 
        // adress change nai hoga 
        System.out.println(sb);
         
    }
}
