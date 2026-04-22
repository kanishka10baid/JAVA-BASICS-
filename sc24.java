import java.util.*;
class sc24
{
    public static void main()
    {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter your choice:");
        int c=a.nextInt();
        switch(c)
        {
            case 1:
                System.out.println("Enter the length :");
                int t=a.nextInt();
                System.out.println("Enter the breadth :");
                int p=a.nextInt();
                System.out.println("Your result is:"+(t*p));
            break;
            case 2:
                System.out.println("Enter the length of the side  :");
                t=a.nextInt();
                System.out.println("Your resut is:"+(t*t));
            break;
            case 3:
                System.out.println("Enter the radius :");
                t=a.nextInt();
                System.out.println("Your result is:"+(3.14*t*t));
            break;
            default:
                System.out.println("Error in your choice");
                
        }
    }
}