public class arrIndexOUtOfBoundExp {
    public static void main(String[] args){
      int num[]={5,4,6,9};
      System.out.println(num[0]);
      System.out.println(num[3]);
      System.out.println("bye");
      System.out.println(num[num.length -1]);
      for (int i =0; i<num.length;i++){
        System.out.println(num[i]);
      }
      //enchnaced for loop for array
      for (int n:num){
        System.out.println(n);
      }

      //array index out of bouund exception

    }
  } 
   