public class pattern7DD {
    public static void main(String[] args) {
        int n=10;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0 && j<(n-1)/2|| j==(n-1)/2 && i>0 && i<n-1 || j==0 || i==n-1 && j<(n-1)/2 ){
                //if(i==0 && j<(n-1)/2){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            //same loop of j we are using to print again the pattern
            System.out.print("    ");
            for(int j=0;j<n;j++){
                if(i==0 && j<(n-1)/2 || j==(n-1)/2 && i>0 && i<n-1 ||j==0|| i==n-1 && j<(n-1)/2){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
