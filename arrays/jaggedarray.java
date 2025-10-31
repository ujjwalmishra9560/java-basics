public class jaggedarray {
    public static void main(String[] args) {
// Jagged arrays 
// no of rows fixed he but no of colums fixed nai he 
// {{5,7,6,5},{8,6},{8,5,6}}
int a[][]={{5,2,3,8},{8,3},{9,4,1}};
for(int i=0 ; i<=2 ; i++)
{
    for(int j=0;j<a[i].length;j++)
    {
        System.out.print(a[i][j] + " ");
    }
    System.out.println();
}
System.out.println(" ");

// jagged array 
int num[][]=new int[3][];
// yha pr ab har row ka size bta rhe he 
num[0]=new int[4];
num[1]=new int[2];
num[2]=new int[3];
System.out.println(num[3]);
for(int i=0 ; i<=2 ; i++)
{
    for(int j=0;j<num[i].length;j++)
    {
        System.out.print(num[i][j] + " ");
    }
    System.out.println();
}
}
}
