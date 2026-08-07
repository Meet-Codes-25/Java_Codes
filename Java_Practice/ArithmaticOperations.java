import java.util.Scanner;
class ArithmaticOperations
{
    int add(int x,int y)
    {
        return x+y;
    }
    int sub(int x,int y)
    {
        return x-y;
    }
    int mul(int x,int y)
    {
        return x*y;
    }
    float Div(int x,int y)
    {
        if(y!=0)
        {
            return x/y;
        }
        else
        {
            System.out.println("Cannot divisible by 0");
            return 0;
        }
    }   
    
    
    
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        ArithmaticOperations a1 = new ArithmaticOperations();
        int a=0;
        int b=0;
        float c=0;
        System.out.println("Enter the value of a:-"+a);
        a=obj.nextInt();
        System.out.println("Enter the value of b:-"+b);
        b=obj.nextInt();

        System.out.println("Addition of a and b is"+a1.add(a,b));
        System.out.println("Subtraction of a and b is"+a1.sub(a,b));
        System.out.println("Multiplication of a and b is"+a1.mul(a,b));
        System.out.println("Division of a and b is"+a1.Div(a,b));
    }
}