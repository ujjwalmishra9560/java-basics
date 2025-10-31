public class Soues1 {
    public static void main(String[] args) {
        //Reversing String Diffrent cases 
        //case1
        String str="ujjwalmishra";
        String str2="";
        for(int i=str.length()-1;i>=0;i--)
        {
            str2=str2+str.charAt(i);
        }
        System.out.println("Before Reversing: " + str);
        System.out.println("After Reversing: "+ str2);

        System.out.println(" ");
        // case2:
        //output : Mishra ujjwal 
        String str1="ujjwal Mishra";
        String res="";
        // jha pe space he wha pe split kr ke ek array de dega 
        String arr[]=str1.split(" ");
        for (int i=arr.length -1 ; i>=0 ; i--)
        {
            res= res + arr[i] + " " ;
        }
        System.out.println("Before Reversing: " + str1);
        System.out.println("After Reversing: "+res);

        System.out.println(" ");
        //case 3 :
        // need output : lawjju arhsim
        str1="Ujjwal Mishra";
        String result="";
        String ar[] = str1.split(" ");
        for (String elem : ar)
        {
            for(int i=elem.length()-1; i>=0;i--)
            {
                result=result+elem.charAt(i);
            }
            result=result+" ";
        }
        System.out.println("Before Reversing: " + str1);
        System.out.println("After Reversing: "+result);
    }
}

