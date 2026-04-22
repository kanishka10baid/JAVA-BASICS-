import java.util.*;
class Leapyear
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the year :");
        float m=a.nextFloat();
        if(m%4==0)
        System.out.println("The year is a leap year");
        else
        System.out.println("The year is not a leap year");
        }
}