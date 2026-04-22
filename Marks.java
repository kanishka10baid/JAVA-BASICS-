import java.util.*;
class Marks
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the marks of  Maths :");
        float m=a.nextFloat();
        System.out.println("Enter the marks of  Biology :");
        float b=a.nextFloat();
        System.out.println("Enter the marks of  English :");
        float e=a.nextFloat();
        System.out.println("Enter the marks of  Chemistry :");
        float c=a.nextFloat();
        System.out.println("Enter the marks of  Physics :");
        float p=a.nextFloat();
        double pe=((m+b+e+p+c)/500)*100;
        System.out.println("The Percentage of all subjects is :"+pe);
    
        }
}