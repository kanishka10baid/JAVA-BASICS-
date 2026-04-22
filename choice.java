import java.util.*;
class choice
{
    public static void main()
    {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter your choice:");
        int c=a.nextInt();
        switch(c)
        {
            case 1:
                System.out.println("Your result is:"+(Math.sqrt(9)));
            break;
            case 2:
                System.out.println("Your resut is:"+Math.abs(126.4));
            break;
            case 3:
                System.out.println("Your result is:"+(Math.ceil(56.7)));
            break;
            case 4:
                System.out.println("Your result is:"+(Math.random()));
            break;
            default:
                System.out.println("Error in your choise");
                
        }
    }
}