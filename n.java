import java.util.*;
class n
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the first number :");
        float m=a.nextFloat();
        System.out.println("Enter the second number :");
        float b=a.nextFloat();
        System.out.println("Enter the second number :");
        float c=a.nextFloat();
        if(m>b && m>c)
        System.out.println("The greatest number is"+m);
        else if(b>m && b>c)
        System.out.println("The greatest number is"+b);
        else
        System.out.println("The greatest number is"+c);
        }
}