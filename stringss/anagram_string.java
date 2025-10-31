import java.util.Arrays;

public class anagram_string {
    public static void main(String[] args) {
        // anagram program 
        //rearranging the word and making a new sentence is angram 
        //ex: keep         peek
        //ex: school master       the classroom
        // steps
        // 1.remove all whitespaces
        // 2.convert to either lower or upper case 
        // 3.convert to an character array
        // 4.  Sort the array 
        // 5.now the compare array 


        String str1="School Master";
        String str2="The classroom";

        String str=str1.replace(" ","");
        String strr=str2.replace(" ","");
        
        str=str.toLowerCase();
        strr=strr.toLowerCase();

        char []ar1 = str.toCharArray();
        char []ar2 = strr.toCharArray();

        Arrays.sort(ar1);
        Arrays.sort(ar2);

        if(Arrays.equals(ar1, ar2))
        {
            System.out.println("it is an anagram program");

        }
        else
        {
            System.out.println("not an anagram program");
        }

    }
}
