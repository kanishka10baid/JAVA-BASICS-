import java.util.*;
class buzzno
{
    public static void main()
    {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        int t=a.nextInt();
        if(t%7==0)
        System.out.println("The number "+ t+"is a buzz no.");
    }
}
