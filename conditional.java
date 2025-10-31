public class conditional {
    public static void main(String[] args) {
        int age=61;
        if(age>=18){
            System.out.println("leagal adult");
        }
        else
        {
            System.out.println("you are  kids");
        }
        //new code
        if(age>=18 && age<=60)
        {
            if(age>20&&age<30)
            {
                System.out.println("you are in 20's");
            }
            else if(age>=30 && age<=40)
            {
                System.out.println("you are in 30's");
            }
            else if(age>40 && age<=50)
            {
                System.out.println("you are in 40's");
            }
            else
            {
                System.out.println("you are still teen");
            }
        }
        else if(age>60)
        {
            System.out.println("you are old man");
        }
        else if(age>=16&& age<18)
        {
            System.out.println("you are teenager");
        }
        else
        {
            System.out.println("you are still a kid");
        }
    }
}

    
