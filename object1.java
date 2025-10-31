class object1
{
    int a ;
    String name;
    public static void main(String[] args) {
        // we can use "new" operator to create an object
        //there is no delete operate in java beacuse 
        // destruction of useless object is the responsibility
        // of the garbage collector
        // object ke pass do chizz hoti he ek obj kya janta he aur kya krr sakta he 
        // variable and methods 

        // delare the variable
        //create the object
        int num=9; 
        System.out.println(num);//primitive variable
        object1 obj =new object1(); //reference variable (as it refer to a object) 
        object1 obj1 = new object1();
        obj1.name="ujjwal" ; 
        System.out.println(obj.name);
        System.out.println(obj.a);

        System.out.println(obj1.name);
        System.out.println(obj1.a);


    }
}
