import java.util.*;
class divisibility
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        float m=a.nextFloat();
        System.out.println("Enter the number :");
        float n=a.nextFloat();
        if(m%n==0)
        System.out.println( m+ "is divisible by"+n);
        else
        System.out.println( m+ "is not divisible by"+n);
    }
}        
