import java.util.*;
class even
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter any number from 1 to 10 :");
        float m=a.nextFloat();
        if((m<10) && (m%2==0))
        System.out.println( m+ "is an even number");
        m++;
    }
}        
