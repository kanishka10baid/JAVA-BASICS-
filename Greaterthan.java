import java.util.*;
class Greaterthan
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the first number :");
        float m=a.nextFloat();
        System.out.println("Enter the second number :");
        float b=a.nextFloat();
        if(m>b)
        System.out.println("The greater number is"+m);
        else
        System.out.println("The greater number is"+b);
        }
}