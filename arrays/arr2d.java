public class arr2d {
    public static void main(String[] args) {
        // a[0][0]=5;
        // a[0][1]=6;
        // a[1][0]=5;
        // a[1][1]=2;
        // a[2][0]=9;
        // a[2][1]=4;
        int a[][]={
                    {5,2},{8,3},{9,4}
                };
        for(int i=0;i<=2;i++){
            for(int j=0;j<=1;j++)
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}

