public class pangram_string {
    public static void main(String[] args)
    {
        boolean flag=false;
        // Pangram program
        // which used all the albhabets
        // The Quick brown fox jumps over lazy dog 
        // step to be folllowed 
        // 1. remove white space if any 
        //2. converting to lower or upper case 
        //  3. conert to an char array 
        // 4. create an empty array of total alphabet size
        String str ="The Quick brown fox Jumps over lazy dog  ";
        str = str.replace(" ", "");
        str=str.toUpperCase();
        char []ch = str.toCharArray();
        int arr[]=new int[26];
        for(int i=0;i<ch.length;i++)
        {
            arr[ch[i]-65]++;  //agar capital he to 97
            //ya har partidcular index ke leeter ko le krr usko ++ me 1 laga de rhe he
            // jo naya array he usme sab 26 ke 26 1 ho jyaegaaa
        }  
        for(int i=0; i<arr.length;i++)
        {
            if(arr[i]==0)
            {
                System.out.println("it is not a pamgram");
                flag=true;
            }
        }
        if(flag==false)
        {
        System.out.println("it is pangram");
        }
    }
}
 
//   # 
//   * #
//   * * # 
//   # * * # 
        // int n=4;
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n;j++){
        //         if(i==j || i==4 && j<=1 ){
        //             System.out.print("# ");
        //         }
        //         else if (i-j==(n-1)/2 || i-j==2 ){
        //             System.out.print("* ");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }
