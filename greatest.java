import java.util.*;
class greatest
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        float m=a.nextFloat();
        System.out.println("Enter the number :");
        float n=a.nextFloat();
        System.out.println("Enter the number :");
        float o=a.nextFloat();
        float c=m>(n>o?n:o)? m:((n>o)?n:o);
        System.out.println("The greatest number is "+ c);
    }
}        
