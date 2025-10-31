public class string2 {
    public static void main(String[] args) {
        // type of string 
        // 1. immutable string
        // eg. string
        // 2. mutable string (changeble)
        // eg. stringBuilder , string buffer
        String brand = "ujjwalmishra";
        System.out.println(brand);
        brand.concat("noida");
        //yah pe concat use krne ke badd bhi string brand change nai hua
        System.out.println(brand);


        StringBuilder a = new StringBuilder("ujjwalmishraa");
        System.out.println(a);
        // stringbuilder me concat use nai krte 
        a.append(" ghaziabad");
        System.out.println(a);
    }
}
