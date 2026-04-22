import java.util.*;
class opElseIf
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        int m=a.nextInt();
        System.out.println("Enter the number :");
        int v=a.nextInt();
        System.out.println("Enter the operator number :");
        int n=a.nextInt();
        if(n==1)
        System.out.println("Addition"+(m+v));
        else if(n==2)
        System.out.println("Subtraction"+(m-v));
        else if(n==3)
        System.out.println("Multiplication"+(m*v));
        else if(n==4)
        System.out.println("Division"+(m/v));
        else
        System.out.println("Invalid");
        }
}
