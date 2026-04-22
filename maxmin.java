import java.util.*;
class maxmin
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the first number :");
        int m=a.nextInt();
        System.out.println("Enter the second number :");
        int b=a.nextInt();
        System.out.println("The minimum number is :"+Math.min(m,b));
        System.out.println("The maximum number is :"+Math.max(m,b));
        }
}