import java.util.*;
class StudentID
{
    public static void main()
    {
       Scanner a=new Scanner(System.in);
       System.out.println("Enter your name :");
       String n=a.next();
       System.out.println("Enter your Age :");
       int r=a.nextInt();
       System.out.println("Enter your Gender :");
       String y=a.next();
         if(y=="F")
        System.out.println("Invalid Category");
        else
        System.out.println( "Valid Category");
    }
}

