class calc
{
    public int add(int x, int y)
    {
        int result=x+y;
        return result;
    }
    public int add(int nums[])
    {
        int result=0;
        for(int n : nums)
        {
            result=result+n;
        }
        return result;
    }
}
public class anonymous_array {
    public static void main(String[] args) {
        
        calc obj=new calc();

        int nums[]={5,8,5,1};
        int result=obj.add(nums);
        System.out.println(result);
        // anonomous arrray
        // ek hi barr hota he
        int anno=obj.add(new int[]{1,4,5,10});
        System.out.println(anno);

        int output=obj.add(5,6);
        System.out.println(output);
    }
}