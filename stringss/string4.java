public class string4 {
    public static void main(String[] args) {
        String s1="ujjwal";
        String s2=new String ("ujjwal");
        System.out.println(s1==s2);
        // string me == operator string ke object ke refrence ko comapre krega 
        // refrence ko check krega 
        System.out.println(s1.equals(s2));
        //equals sirf value ko comapre krega 
        System.out.println(s1.equalsIgnoreCase(s2));
    }

}