public class Stringbuffer3 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        //create an empty stringbuffer with default initial capacity of "16"
        //agra 17 he to by default 34 ho jaega ((16+1)*2)
        System.out.println(sb.capacity());
        sb.append("abcdefghijklmnop");
        System.out.println(sb.capacity());
        sb.append("q");
        System.out.println(sb.capacity());
        System.out.println(sb.length());//how mnay character are present 

        StringBuffer str2=new StringBuffer("Sachin");
        System.out.println(str2);
        // yha pe capacity 16+6 ayyegii agar name phle hi le lenge too 
     
        System.out.println(str2.capacity());
        System.out.println(str2.charAt(2));
        // setcharat ka return type void he to direct SOPLN se print nai hoga
        str2.setCharAt(1,'B'); //Sachin or SBchin
        System.out.println(str2);
        

System.out.println("builder");
        StringBuilder sb1=new StringBuilder(150);
        System.out.println(sb1.capacity());
        sb1.append("ujjwal is ");
        // agra size phle se liya he to append me nai badega turant 
        System.out.println(sb1);
        System.out.println(sb1.capacity());


// ye method jitni capacity he wo kamm kr ke character ke equal kr dega 
        sb1.trimToSize();
        System.out.println(sb1.capacity());

            
          
        
        
        
    }
}
