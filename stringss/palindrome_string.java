public class palindrome_string {
    public static void main(String[] args) {
        String str1="NITIN";
        String str2="";
        for (int i=str1.length()-1;i>=0;i--)
        {
            str2=str2+str1.charAt(i);
        }
        System.out.println(str2);
        if(str1.equals(str2))
        {
            System.out.println("given string is a palindrome number");
        }
        else
        {
            System.out.println("not a palindrome");
        }
    }
}
