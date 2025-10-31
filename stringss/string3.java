public class string3 {
    public static void main(String[] args) {
        String s1="pw";
        String s2="pw";
        //memory scp ke andar allocate ho rhi he
        //no duplicate are allowed 
        System.out.println(s1);
        System.out.println(s1==s2);
        String s3=new String("ujjwal");
        String s4=new String("ujjwal");
        //memory heap ke andar and scp ke bahar allocate ho rhi he 
        // dupliate are allowed he 
        System.out.println(s3);
        System.out.println(s3==s4);
    }
}
