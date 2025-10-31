public class arr_enchaned {
    public static void main(String[] args) {
        int num[]={4,5,6,8,2};
        
        for(int i:num)
        {
            System.out.print(i + " ");
        }
        System.out.println();

// enchanced for loop for 2d array

        int a[][]={{5,2,3,8},{8,3},{9,4,1}};
        for(int j[] :a)
        //yha pr j[] ek pura apna row ko array bana dega 
        {
            for(int k :j)
            // then j array se fetch kr rha he 
            {
            System.out.println(k);
        }
    }
}
}
